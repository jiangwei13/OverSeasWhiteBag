# Pangle Mediation 8.1.6.8：与当前 pag-sdk-ad AAR 自带 consumer 规则保持一致。
# 这些规则是现有历史规则的版本化兜底；升级 SDK 时须重新核对 AAR 内 proguard.txt。
-keep class com.bytedance.sdk.** { *; }
-keep class com.bytedance.adsdk.** { *; }
-keep class com.bytedance.mobsec.** { *; }
-keep class com.bytedance.applog.** { *; }
-keep class com.apm.insight.** { *; }
-keep class com.bykv.vk.openvk.component.** { *; }
-keep class com.bykv.vk.openvk.preload.** { *; }
-keep class com.com.bytedance.overseas.sdk.** { *; }
-keep class ms.bd.o.Pgl.** { *; }
-keep class com.iab.omid.library.bytedance2.** { *; }
-keep class com.pgl.ssdk.** { *; }
-keep class com.bytedance.sdk.openadsdk.mediation.adr.collect.** { *; }

#穿山甲融合混淆
-keep class bykvm*.** { *; }
-keep class com.bytedance.msdk.adapter.**{ public *; }
-keep class com.bytedance.msdk.api.** {
 public *;
}
-keep class com.bytedance.msdk.base.TTBaseAd{*;}
-keep class com.bytedance.msdk.adapter.TTAbsAdLoaderAdapter{
    public *;
    protected <fields>;
}
