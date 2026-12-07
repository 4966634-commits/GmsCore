package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.internal.zzau;
import com.google.android.gms.wearable.internal.zzba;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.gms.wearable.internal.zzbo;
import com.google.android.gms.wearable.internal.zzbx;
import com.google.android.gms.wearable.internal.zzdg;
import com.google.android.gms.wearable.internal.zzex;
import com.google.android.gms.wearable.internal.zzff;
import com.google.android.gms.wearable.internal.zzgb;
import com.google.android.gms.wearable.internal.zzgs;
import com.google.android.gms.wearable.internal.zzhf;
import com.google.android.gms.wearable.internal.zzhw;
import com.google.android.gms.wearable.internal.zzkx;
import com.google.android.gms.wearable.internal.zzlk;
import com.google.android.gms.wearable.internal.zzlr;
import com.google.android.gms.wearable.internal.zzmf;
import com.google.android.gms.wearable.internal.zznw;
import com.google.android.gms.wearable.internal.zzop;
import com.google.android.gms.wearable.internal.zzqt;
import com.oplus.aiunit.vision.icd;

/* loaded from: classes3.dex */
public class Wearable {

    @NonNull
    @Deprecated
    public static final a<WearableOptions> API;
    private static final a.g zza;
    private static final a.AbstractC0197a zzb;

    @NonNull
    @Deprecated
    public static final DataApi DataApi = new zzgs();

    @NonNull
    @Deprecated
    public static final CapabilityApi CapabilityApi = new zzau();

    @NonNull
    @Deprecated
    public static final MessageApi MessageApi = new zzkx();

    @NonNull
    @Deprecated
    public static final NodeApi NodeApi = new zzlr();

    @NonNull
    @Deprecated
    public static final ChannelApi ChannelApi = new zzbo();

    public static final class WearableOptions implements a.d, a.d.InterfaceC0199d {

        @NonNull
        public static final WearableOptions zza = new WearableOptions(new Builder());
        private final Looper zzb;

        public static class Builder {
            private Looper zza;

            @NonNull
            public WearableOptions build() {
                return new WearableOptions(this, null);
            }

            @NonNull
            public Builder setLooper(@NonNull Looper looper) {
                this.zza = looper;
                return this;
            }

            public final /* synthetic */ Looper zza() {
                return this.zza;
            }
        }

        private WearableOptions(Builder builder) {
            this.zzb = builder.zza();
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof WearableOptions;
        }

        public int hashCode() {
            return icd.b(WearableOptions.class);
        }

        public final /* synthetic */ b.a zza() {
            Looper looper = this.zzb;
            return looper != null ? new b.a.C0200a().b(looper).a() : b.a.c;
        }

        public /* synthetic */ WearableOptions(Builder builder, byte[] bArr) {
            this(builder);
        }
    }

    static {
        a.g gVar = new a.g();
        zza = gVar;
        zzx zzxVar = new zzx();
        zzb = zzxVar;
        API = new a<>("Wearable.API", zzxVar, gVar);
    }

    private Wearable() {
    }

    @NonNull
    @zzv
    public static AmsClient getAmsClient(@NonNull Context context) {
        return new com.google.android.gms.wearable.internal.zzn(context, b.a.c);
    }

    @NonNull
    @zzv
    public static AncsClient getAncsClient(@NonNull Context context) {
        return new com.google.android.gms.wearable.internal.zzq(context, b.a.c);
    }

    @NonNull
    @zzv
    public static AppClient getAppClient(@NonNull Activity activity) {
        return new com.google.android.gms.wearable.internal.zzz(activity, b.a.c);
    }

    @NonNull
    public static CapabilityClient getCapabilityClient(@NonNull Activity activity) {
        return new zzba(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static CarrierAuthClient getCarrierAuthClient(@NonNull Activity activity) {
        return new zzbj(activity, b.a.c);
    }

    @NonNull
    public static ChannelClient getChannelClient(@NonNull Activity activity) {
        return new zzbx(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static ClearcutLoggingClient getClearcutLoggingClient(@NonNull Activity activity) {
        return new zzdg(activity);
    }

    @NonNull
    @zzv
    public static ConnectionClient getConnectionClient(@NonNull Activity activity) {
        return new zzex(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static ConnectionManager getConnectionManager(@NonNull Activity activity) {
        return new zzff(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static ConsentClient getConsentClient(@NonNull Activity activity) {
        return new zzgb(activity, b.a.c);
    }

    @NonNull
    public static DataClient getDataClient(@NonNull Activity activity) {
        return new zzhf(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static ExperienceClient getExperienceClient(@NonNull Activity activity) {
        return new zzhw(activity, b.a.c);
    }

    @NonNull
    public static MessageClient getMessageClient(@NonNull Activity activity) {
        return new zzlk(activity, b.a.c);
    }

    @NonNull
    public static NodeClient getNodeClient(@NonNull Activity activity) {
        return new zzmf(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static TelephonyClient getTelephonyClient(@NonNull Activity activity) {
        return new zznw(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static WearBackupClient getWearBackupClient(@NonNull Activity activity) {
        return new zzop(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static WifiClient getWifiClient(@NonNull Activity activity) {
        return new zzqt(activity, b.a.c);
    }

    @NonNull
    @zzv
    public static AppClient getAppClient(@NonNull Context context) {
        return new com.google.android.gms.wearable.internal.zzz(context, b.a.c);
    }

    @NonNull
    public static CapabilityClient getCapabilityClient(@NonNull Activity activity, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzba(activity, wearableOptions.zza());
    }

    @NonNull
    @zzv
    public static CarrierAuthClient getCarrierAuthClient(@NonNull Context context) {
        return new zzbj(context, b.a.c);
    }

    @NonNull
    public static ChannelClient getChannelClient(@NonNull Activity activity, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzbx(activity, wearableOptions.zza());
    }

    @NonNull
    @zzv
    public static ClearcutLoggingClient getClearcutLoggingClient(@NonNull Context context) {
        return new zzdg(context);
    }

    @NonNull
    @zzv
    public static ConnectionClient getConnectionClient(@NonNull Context context) {
        return new zzex(context, b.a.c);
    }

    @NonNull
    @zzv
    public static ConnectionManager getConnectionManager(@NonNull Context context) {
        return new zzff(context, b.a.c);
    }

    @NonNull
    @zzv
    public static ConsentClient getConsentClient(@NonNull Context context) {
        return new zzgb(context, b.a.c);
    }

    @NonNull
    public static DataClient getDataClient(@NonNull Activity activity, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzhf(activity, wearableOptions.zza());
    }

    @NonNull
    @zzv
    public static ExperienceClient getExperienceClient(@NonNull Context context) {
        return new zzhw(context, b.a.c);
    }

    @NonNull
    public static MessageClient getMessageClient(@NonNull Activity activity, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzlk(activity, wearableOptions.zza());
    }

    @NonNull
    public static NodeClient getNodeClient(@NonNull Activity activity, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzmf(activity, wearableOptions.zza());
    }

    @NonNull
    @zzv
    public static TelephonyClient getTelephonyClient(@NonNull Context context) {
        return new zznw(context, b.a.c);
    }

    @NonNull
    @zzv
    public static WearBackupClient getWearBackupClient(@NonNull Context context) {
        return new zzop(context, b.a.c);
    }

    @NonNull
    @zzv
    public static WifiClient getWifiClient(@NonNull Context context) {
        return new zzqt(context, b.a.c);
    }

    @NonNull
    public static CapabilityClient getCapabilityClient(@NonNull Context context) {
        return new zzba(context, b.a.c);
    }

    @NonNull
    public static ChannelClient getChannelClient(@NonNull Context context) {
        return new zzbx(context, b.a.c);
    }

    @NonNull
    public static DataClient getDataClient(@NonNull Context context) {
        return new zzhf(context, b.a.c);
    }

    @NonNull
    public static MessageClient getMessageClient(@NonNull Context context) {
        return new zzlk(context, b.a.c);
    }

    @NonNull
    public static NodeClient getNodeClient(@NonNull Context context) {
        return new zzmf(context, b.a.c);
    }

    @NonNull
    public static CapabilityClient getCapabilityClient(@NonNull Context context, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzba(context, wearableOptions.zza());
    }

    @NonNull
    public static ChannelClient getChannelClient(@NonNull Context context, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzbx(context, wearableOptions.zza());
    }

    @NonNull
    public static DataClient getDataClient(@NonNull Context context, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzhf(context, wearableOptions.zza());
    }

    @NonNull
    public static MessageClient getMessageClient(@NonNull Context context, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzlk(context, wearableOptions.zza());
    }

    @NonNull
    public static NodeClient getNodeClient(@NonNull Context context, @NonNull WearableOptions wearableOptions) {
        Preconditions.checkNotNull(wearableOptions, "options must not be null");
        return new zzmf(context, wearableOptions.zza());
    }
}
