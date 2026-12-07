package com.heytap.health.devicemanager.storage;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.hnh;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012:\u0010\u000b\u001a6\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u0010\u0010\u0011B;\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u0010\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$RH\u0010\u000b\u001a6\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010&R\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&R\"\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00018\u00000'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/devicemanager/storage/Storage;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "spPrefixKey", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "last", "current", "", "equals", "Lkotlin/Function1;", "", "toArray", "toObj", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "objKey", "obj", "f", "(Ljava/lang/String;Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Object;", "d", "bytes", "g", "(Ljava/lang/String;[B)Z", "b", "key", "", "e", "(Ljava/lang/String;)V", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/HashMap;", "Ljava/util/HashMap;", "mCacheMap", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Storage<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String spPrefixKey;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, T, Boolean> equals;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, byte[]> toArray;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<byte[], T> toObj;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, T> mCacheMap;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.devicemanager.storage.Storage$1, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Object, Object, Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2, Objects.class, "equals", "equals(Ljava/lang/Object;Ljava/lang/Object;)Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function2
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(Objects.equals(obj, obj2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Storage(@NotNull String spPrefixKey, @NotNull Function2<? super T, ? super T, Boolean> equals, @NotNull Function1<? super T, byte[]> toArray, @NotNull Function1<? super byte[], ? extends T> toObj) {
        Intrinsics.checkNotNullParameter(spPrefixKey, "spPrefixKey");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(toArray, "toArray");
        Intrinsics.checkNotNullParameter(toObj, "toObj");
        this.spPrefixKey = spPrefixKey;
        this.equals = equals;
        this.toArray = toArray;
        this.toObj = toObj;
        this.mCacheMap = new HashMap<>();
    }

    @Nullable
    public final T a(@NotNull String objKey) {
        T tB;
        Intrinsics.checkNotNullParameter(objKey, "objKey");
        synchronized (this) {
            tB = this.mCacheMap.get(objKey);
            if (tB == null) {
                tB = b(objKey);
                this.mCacheMap.put(objKey, tB);
            }
        }
        return tB;
    }

    public final T b(String objKey) {
        byte[] bArrI = hnh.l().i(c(objKey), null);
        if (bArrI == null) {
            return null;
        }
        try {
            return this.toObj.invoke(bArrI);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String c(String objKey) {
        return this.spPrefixKey + "_" + objKey;
    }

    @Nullable
    public final T d(@NotNull String objKey) {
        T tRemove;
        Intrinsics.checkNotNullParameter(objKey, "objKey");
        synchronized (this) {
            tRemove = this.mCacheMap.remove(objKey);
            e(c(objKey));
        }
        return tRemove;
    }

    public final void e(String key) {
        hnh.l().H(key);
    }

    public final boolean f(@NotNull String objKey, @Nullable T obj) {
        boolean zG;
        Intrinsics.checkNotNullParameter(objKey, "objKey");
        synchronized (this) {
            boolean zBooleanValue = this.equals.invoke(this.mCacheMap.get(objKey), obj).booleanValue();
            this.mCacheMap.put(objKey, obj);
            zG = (zBooleanValue || obj == null) ? false : g(objKey, this.toArray.invoke(obj));
        }
        return zG;
    }

    public final boolean g(String objKey, byte[] bytes) {
        hnh.l().E(c(objKey), bytes);
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Storage(@NotNull String spPrefixKey, @NotNull Function1<? super T, byte[]> toArray, @NotNull Function1<? super byte[], ? extends T> toObj) {
        this(spPrefixKey, AnonymousClass1.INSTANCE, toArray, toObj);
        Intrinsics.checkNotNullParameter(spPrefixKey, "spPrefixKey");
        Intrinsics.checkNotNullParameter(toArray, "toArray");
        Intrinsics.checkNotNullParameter(toObj, "toObj");
    }
}
