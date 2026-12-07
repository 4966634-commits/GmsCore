package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.oplus.aiunit.vision.a0s;
import com.oplus.aiunit.vision.bur;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.j9s;
import com.oplus.aiunit.vision.y0s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Deprecated
/* loaded from: classes3.dex */
public class AppMeasurement {
    public static volatile AppMeasurement b;
    public final b a;

    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @NonNull
        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @NonNull
        @Keep
        public String mExpiredEventName;

        @NonNull
        @Keep
        public Bundle mExpiredEventParams;

        @NonNull
        @Keep
        public String mName;

        @NonNull
        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @NonNull
        @Keep
        public String mTimedOutEventName;

        @NonNull
        @Keep
        public Bundle mTimedOutEventParams;

        @NonNull
        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @NonNull
        @Keep
        public String mTriggeredEventName;

        @NonNull
        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @NonNull
        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        @VisibleForTesting
        public ConditionalUserProperty(@NonNull Bundle bundle) {
            ise.l(bundle);
            this.mAppId = (String) a0s.a(bundle, "app_id", String.class, null);
            this.mOrigin = (String) a0s.a(bundle, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
            this.mName = (String) a0s.a(bundle, "name", String.class, null);
            this.mValue = a0s.a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) a0s.a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) a0s.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) a0s.a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) a0s.a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) a0s.a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) a0s.a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) a0s.a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) a0s.a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) a0s.a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) a0s.a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) a0s.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) a0s.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public interface a extends y0s {
    }

    public static abstract class b implements j9s {
        public b() {
        }
    }

    public AppMeasurement(bur burVar) {
        this.a = new com.google.android.gms.measurement.a(burVar);
    }

    @VisibleForTesting
    public static AppMeasurement a(Context context, String str, String str2) {
        if (b == null) {
            synchronized (AppMeasurement.class) {
                try {
                    if (b == null) {
                        j9s j9sVarB = b(context, null);
                        if (j9sVarB != null) {
                            b = new AppMeasurement(j9sVarB);
                        } else {
                            b = new AppMeasurement(bur.a(context, new zzdl(0L, 0L, true, null, null, null, null, null), null));
                        }
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static j9s b(Context context, Bundle bundle) {
        return (j9s) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
    }

    @NonNull
    @Keep
    @Deprecated
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    public static AppMeasurement getInstance(@NonNull Context context) {
        return a(context, null, null);
    }

    @Keep
    public void beginAdUnitExposure(@NonNull @Size(min = 1) String str) {
        this.a.zzb(str);
    }

    @Keep
    public void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.a.b(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(@NonNull @Size(min = 1) String str) {
        this.a.zzc(str);
    }

    @Keep
    public long generateEventId() {
        return this.a.zza();
    }

    @NonNull
    @Keep
    public String getAppInstanceId() {
        return this.a.zzf();
    }

    @NonNull
    @Keep
    @WorkerThread
    public List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @NonNull @Size(max = 23, min = 1) String str2) {
        List<Bundle> listA = this.a.a(str, str2);
        ArrayList arrayList = new ArrayList(listA == null ? 0 : listA.size());
        Iterator<Bundle> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty(it.next()));
        }
        return arrayList;
    }

    @NonNull
    @Keep
    public String getCurrentScreenClass() {
        return this.a.zzg();
    }

    @NonNull
    @Keep
    public String getCurrentScreenName() {
        return this.a.zzh();
    }

    @NonNull
    @Keep
    public String getGmpAppId() {
        return this.a.zzi();
    }

    @Keep
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size(min = 1) String str) {
        return this.a.zza(str);
    }

    @NonNull
    @Keep
    @VisibleForTesting
    @WorkerThread
    public Map<String, Object> getUserProperties(@NonNull String str, @NonNull @Size(max = 24, min = 1) String str2, boolean z) {
        return this.a.f(str, str2, z);
    }

    @Keep
    public void logEventInternal(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.a.c(str, str2, bundle);
    }

    public void registerOnMeasurementEventListener(@NonNull a aVar) {
        this.a.d(aVar);
    }

    @Keep
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        ise.l(conditionalUserProperty);
        b bVar = this.a;
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString(TtmlNode.ATTR_TTS_ORIGIN, str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            a0s.b(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        bVar.zza(bundle);
    }

    public void unregisterOnMeasurementEventListener(@NonNull a aVar) {
        this.a.e(aVar);
    }

    public AppMeasurement(j9s j9sVar) {
        this.a = new com.google.android.gms.measurement.b(j9sVar);
    }
}
