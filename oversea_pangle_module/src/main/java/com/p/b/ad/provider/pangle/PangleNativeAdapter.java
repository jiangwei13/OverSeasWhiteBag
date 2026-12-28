package com.p.b.ad.provider.pangle;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

//import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.p.b.ad.action.AdActionListener;
import com.p.b.ad.core.AdCapabilities;
import com.p.b.ad.core.AdError;
import com.p.b.ad.core.AdSlot;
import com.p.b.pl223.hhoosstt.GAdBase;
import com.p.b.pl223.hhoosstt.NConst;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Pangle Native Adapter，独立负责素材渲染与交互 View 注册。 */
public final class PangleNativeAdapter extends GAdBase {
    private volatile PAGNativeAd ad;
    private volatile PAGMediaView mediaView;
    private volatile ViewGroup renderedRoot;
    private final PangleRevenueReporter revenueReporter = new PangleRevenueReporter();

    PangleNativeAdapter(AdSlot slot, AdCapabilities capabilities) {
        super(slot.getPlacementId(), slot.getProvider(), slot.getFormat(), capabilities, slot.getLoadPolicy());
    }

    @Override
    protected void load(Context context) {
        final long generation = getActiveLoadGeneration();
        final long waterfallGeneration = getActiveWaterfallGeneration();
        Activity activity = PangleActivityUtils.findValidActivity(context);
        if (activity == null) {
            callLoadFail(generation, AdError.invalid(
                    AdError.Stage.LOAD, "Pangle Native 加载缺少有效 Activity"));
            return;
        }
        PAGNativeAd.loadAd(
                getPlacementId(),
                new PAGNativeRequest(),
                new PAGNativeAdLoadCallback() {
                    @Override public void onError(PAGErrorModel error) {
                        AdError adError = PangleMapper.error(error, AdError.Stage.LOAD);
                        // 终态失败层桥在前：错误码进 layer_error_code_counts，attempt 自动补记。
                        onWaterfallLayerFailed(waterfallGeneration, adError, PangleMapper.syntheticLayer());
                        callLoadFail(generation, adError);
                    }
                    @Override public void onAdLoaded(PAGNativeAd loadedAd) {
                        if (!isActiveLoadGeneration(generation)) return;
                        if (loadedAd == null) {
                            AdError adError = AdError.invalid(
                                    AdError.Stage.LOAD, "Pangle Native 返回空广告");
                            onWaterfallLayerFailed(waterfallGeneration, adError, PangleMapper.syntheticLayer());
                            callLoadFail(generation, adError);
                            return;
                        }
                        ad = loadedAd;
                        revenueReporter.onAdLoaded(loadedAd);
                        // 终态成功层桥在前：胜出网络先进层记录再报成功。
                        onWaterfallLayerLoaded(PangleMapper.winLayerOrNullSafety(loadedAd));
                        callLoadSuccess(generation);
                    }
                });
    }

    @Override public boolean isReady() { return ad != null && isStateReady(); }

    @Override
    public void show(Activity activity, ViewGroup container, AdActionListener listener) {
        PAGNativeAd current = ad;
        if (!isReady()) {
            rejectShow(listener, AdError.invalid(AdError.Stage.SHOW, "Native 广告未就绪"));
            return;
        }
        if (!beginShow(listener)) return;
        if (!PangleActivityUtils.isValid(activity) || container == null || current == null) {
            callShowFail(AdError.invalid(AdError.Stage.SHOW, "Native Activity、容器或广告未就绪"));
            return;
        }
        PAGNativeAdData data = current.getNativeAdData();
        if (data == null) {
            clearRenderedAd(current, null);
            callShowFail(AdError.invalid(AdError.Stage.SHOW, "Pangle Native 素材为空"));
            return;
        }
        final NativeViews views;
        try {
            views = createNativeViews(activity, data);
            renderedRoot = views.root;
            mediaView = data.getMediaView();
            if (mediaView != null) {
                detachFromParent(mediaView);
                views.mediaContainer.addView(mediaView, new FrameLayout.LayoutParams(-1, -1));
            }
            attachOptionalView(views.adLogoContainer, data.getAdLogoView());
            attachOptionalView(views.adChoicesContainer, data.getAdChoicesView());
            bindTextAndIcon(data, views);

            List<View> clickViews = new ArrayList<>();
            Collections.addAll(
                    clickViews,
                    views.title,
                    views.description,
                    views.icon,
                    views.cta,
                    views.mediaContainer);
            // Pangle 8.4 移除了 PAGViewBinder，改用 registerViewForInteraction(ViewGroup, 可点击, 可关闭, 广告标, callback)。
            List<View> closeViews = new ArrayList<>();
            closeViews.add(views.close);
            current.registerViewForInteraction(
                    views.root,
                    clickViews,
                    closeViews,
                    views.adChoicesContainer,
                    new PAGNativeAdInteractionCallback() {
                        @Override public void onAdShowed() {
                            callAdShow(PangleMapper.metadata(
                                    current, getAdFormat(), getPlacementId()));
                        }
                        @Override public void onAdClicked() {
                            callAdClicked(PangleMapper.metadata(
                                    current, getAdFormat(), getPlacementId()));
                        }
                        @Override public void onAdDismissed() {
                            clearRenderedAd(current, views.root);
                            callAdClose();
                        }
                    });
            container.removeAllViews();
            container.setVisibility(View.VISIBLE);
            container.addView(views.root, new ViewGroup.LayoutParams(-1, -2));
        } catch (RuntimeException error) {
            clearRenderedAd(current, renderedRoot);
            callShowFail(AdError.internal(AdError.Stage.SHOW, error));
        }
    }

    private void bindTextAndIcon(PAGNativeAdData data, NativeViews views) {
        views.title.setText(textOrEmpty(data.getTitle()));
        views.description.setText(textOrEmpty(data.getDescription()));
        String button = textOrEmpty(data.getButtonText());
        views.cta.setText(button.isEmpty() ? "Open" : button);
        PAGImageItem icon = data.getIcon();
        if (icon != null && icon.getImageUrl() != null && !icon.getImageUrl().trim().isEmpty()) {
            Picasso.get().load(icon.getImageUrl()).fit().centerCrop().into(views.icon);
        }
    }

    private NativeViews createNativeViews(Context context, PAGNativeAdData data) {
        int pad = dp(context, 10);
        FrameLayout root = new FrameLayout(context);
        root.setBackgroundColor(Color.WHITE);
        LinearLayout column = new LinearLayout(context);
        column.setOrientation(LinearLayout.VERTICAL);
        column.setPadding(pad, pad, pad, pad);
        root.addView(column, new FrameLayout.LayoutParams(-1, -2));

        FrameLayout media = new FrameLayout(context);
        media.setBackgroundColor(Color.parseColor("#F1F1F1"));
        column.addView(media, new LinearLayout.LayoutParams(-1, dp(context, 180)));

        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, pad, 0, 0);
        column.addView(row, new LinearLayout.LayoutParams(-1, -2));
        ImageView icon = new ImageView(context);
        icon.setScaleType(ImageView.ScaleType.CENTER_CROP);
        row.addView(icon, new LinearLayout.LayoutParams(dp(context, 48), dp(context, 48)));
        LinearLayout texts = new LinearLayout(context);
        texts.setOrientation(LinearLayout.VERTICAL);
        texts.setPadding(pad, 0, pad, 0);
        row.addView(texts, new LinearLayout.LayoutParams(0, -2, 1f));
        TextView title = text(context, "#222222", 14, true, 1);
        TextView description = text(context, "#666666", 12, false, 2);
        texts.addView(title, new LinearLayout.LayoutParams(-1, -2));
        texts.addView(description, new LinearLayout.LayoutParams(-1, -2));
        TextView cta = text(context, "#FFFFFF", 12, true, 1);
        cta.setGravity(Gravity.CENTER);
        cta.setPadding(pad, dp(context, 6), pad, dp(context, 6));
        cta.setBackgroundColor(Color.parseColor("#15539B"));
        row.addView(cta, new LinearLayout.LayoutParams(dp(context, 76), -2));

        TextView close = text(context, "#FFFFFF", 18, true, 1);
        close.setText("×");
        close.setGravity(Gravity.CENTER);
        close.setBackgroundColor(Color.argb(140, 0, 0, 0));
        root.addView(close, new FrameLayout.LayoutParams(
                dp(context, 30), dp(context, 30), Gravity.TOP | Gravity.END));
        FrameLayout choices = new FrameLayout(context);
        root.addView(choices, new FrameLayout.LayoutParams(
                dp(context, 36), dp(context, 22), Gravity.TOP | Gravity.START));
        FrameLayout logo = new FrameLayout(context);
        root.addView(logo, new FrameLayout.LayoutParams(
                dp(context, 60), dp(context, 24), Gravity.BOTTOM | Gravity.START));
        return new NativeViews(root, media, icon, title, description, cta, close, choices, logo);
    }

    private static TextView text(Context context, String color, int size, boolean bold, int maxLines) {
        TextView view = new TextView(context);
        view.setTextColor(Color.parseColor(color));
        view.setTextSize(size);
        view.setMaxLines(maxLines);
        if (bold) view.setTypeface(Typeface.DEFAULT_BOLD);
        return view;
    }

    private static void attachOptionalView(ViewGroup target, View child) {
        if (target == null || child == null) return;
        detachFromParent(child);
        target.addView(child, new ViewGroup.LayoutParams(-1, -1));
    }

    private static void detachFromParent(View view) {
        if (view != null && view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    private void clearRenderedAd(PAGNativeAd current, View root) {
        // Pangle 8.4 无 unregisterView，解绑由 SDK 在广告生命周期结束时自行处理。
        if (ad == current) ad = null;
        revenueReporter.clear(current);
        PAGMediaView currentMedia = mediaView;
        mediaView = null;
        if (currentMedia != null) {
            try {
                currentMedia.close();
            } catch (RuntimeException ignored) {
                // 展示失败清理不能覆盖原始错误。
            }
        }
        detachFromParent(root);
        if (renderedRoot == root) renderedRoot = null;
    }

    private static String textOrEmpty(String value) { return value == null ? "" : value; }
    private static int dp(Context context, int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override protected int getType() { return NConst.NATIVE; }
    @Override public boolean isNeedContentViewShow() { return true; }

    @Override
    public void onDestory() {
        super.onDestory();
        clearRenderedAd(ad, renderedRoot);
        revenueReporter.clear();
    }

    private static final class NativeViews {
        final FrameLayout root;
        final FrameLayout mediaContainer;
        final ImageView icon;
        final TextView title;
        final TextView description;
        final TextView cta;
        final TextView close;
        final FrameLayout adChoicesContainer;
        final FrameLayout adLogoContainer;

        NativeViews(
                FrameLayout root,
                FrameLayout mediaContainer,
                ImageView icon,
                TextView title,
                TextView description,
                TextView cta,
                TextView close,
                FrameLayout adChoicesContainer,
                FrameLayout adLogoContainer) {
            this.root = root;
            this.mediaContainer = mediaContainer;
            this.icon = icon;
            this.title = title;
            this.description = description;
            this.cta = cta;
            this.close = close;
            this.adChoicesContainer = adChoicesContainer;
            this.adLogoContainer = adLogoContainer;
        }
    }
}
