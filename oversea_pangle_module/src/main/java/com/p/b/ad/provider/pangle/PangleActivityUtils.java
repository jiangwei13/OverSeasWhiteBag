package com.p.b.ad.provider.pangle;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;

/** Pangle Mediation 请求必须使用仍可交互的 Activity。 */
final class PangleActivityUtils {
    private PangleActivityUtils() {
    }

    static Activity findValidActivity(Context context) {
        Context current = context;
        while (current != null) {
            if (current instanceof Activity) {
                Activity activity = (Activity) current;
                return isValid(activity) ? activity : null;
            }
            if (!(current instanceof ContextWrapper)) return null;
            Context base = ((ContextWrapper) current).getBaseContext();
            if (base == current) return null;
            current = base;
        }
        return null;
    }

    static boolean isValid(Activity activity) {
        return activity != null
                && !activity.isFinishing()
                && (Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN_MR1
                    || !activity.isDestroyed());
    }
}
