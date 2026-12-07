package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.IBinder;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\u000bR#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/d6e;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Landroid/os/IBinder;", zzfjs.zzad, "", IDeviceEvent.FLAG_MAC, "model", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/os/IBinder;Ljava/lang/String;Ljava/lang/String;)V", "C", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "Landroid/os/IBinder$DeathRecipient;", "n", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "B", "()Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "mDeathRecipientMap", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nPairBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PairBusiness\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,83:1\n17#2,9:84\n17#2,9:93\n*S KotlinDebug\n*F\n+ 1 PairBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PairBusiness\n*L\n33#1:84,9\n42#1:93,9\n*E\n"})
/* loaded from: classes10.dex */
public final class d6e extends s41 {

    @NotNull
    public static final d6e m = new d6e();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final LockDMHashMap<IBinder, IBinder.DeathRecipient> mDeathRecipientMap = new LockDMHashMap<>();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/d6e$a;", "Landroid/os/IBinder$DeathRecipient;", "", "mMac", "mModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "binderDied", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getMMac", "()Ljava/lang/String;", "setMMac", "(Ljava/lang/String;)V", "b", "getMModel", "setMModel", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements IBinder.DeathRecipient {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public String mMac;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public String mModel;

        public a(@NotNull String mMac, @NotNull String mModel) {
            Intrinsics.checkNotNullParameter(mMac, "mMac");
            Intrinsics.checkNotNullParameter(mModel, "mModel");
            this.mMac = mMac;
            this.mModel = mModel;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            d6e d6eVar = d6e.m;
            if (d6eVar.B().containsValue(this)) {
                gp4.d(d6eVar.getTAG(), "device pairing binderDied mac:" + d7b.a(this.mMac) + ",model:" + this.mModel);
                DMLocalDeviceManager.a.z(this.mMac).n().c();
                lo4.managerApi.disconnectDeviceByMac(new DMPairParams(this.mMac, this.mModel, "device pairing binderDied", 0, null, null, null, 120, null));
                yx1.a.m(this.mMac);
                Set<Map.Entry<IBinder, IBinder.DeathRecipient>> setEntrySet = d6eVar.B().entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<Map.Entry<IBinder, IBinder.DeathRecipient>> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry<IBinder, IBinder.DeathRecipient> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry<IBinder, IBinder.DeathRecipient> entry = next;
                    if (Intrinsics.areEqual(this, entry.getValue())) {
                        entry.getKey().unlinkToDeath(this, 0);
                        it.remove();
                        return;
                    }
                }
            }
        }
    }

    public d6e() {
        super("Pair");
    }

    public final void A(@NotNull IBinder token, @NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        LockDMHashMap<IBinder, IBinder.DeathRecipient> lockDMHashMap = mDeathRecipientMap;
        try {
            lockDMHashMap.writeLock();
            gp4.d(m.getTAG(), "addPairMonitor mac:" + d7b.a(mac) + ",model:" + model);
            a aVar = new a(mac, model);
            token.linkToDeath(aVar, 0);
            lockDMHashMap.put(token, aVar);
        } finally {
            lockDMHashMap.writeUnLock();
        }
    }

    @NotNull
    public final LockDMHashMap<IBinder, IBinder.DeathRecipient> B() {
        return mDeathRecipientMap;
    }

    public final void C(@NotNull IBinder token, @Nullable String mac, @Nullable String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        LockDMHashMap<IBinder, IBinder.DeathRecipient> lockDMHashMap = mDeathRecipientMap;
        try {
            lockDMHashMap.writeLock();
            IBinder.DeathRecipient deathRecipient = lockDMHashMap.get(token);
            if (deathRecipient != null) {
                gp4.d(m.getTAG(), "removePairMonitor mac:" + d7b.a(mac) + ",model:" + model);
                token.unlinkToDeath(deathRecipient, 0);
                lockDMHashMap.remove(token);
            }
            Unit unit = Unit.INSTANCE;
            lockDMHashMap.writeUnLock();
        } catch (Throwable th) {
            lockDMHashMap.writeUnLock();
            throw th;
        }
    }
}
