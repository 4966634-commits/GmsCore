package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.protobuf.ByteString;
import com.heytap.health.watch.notification.HealthNotificationBean;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0003J\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u0017¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J=\u0010+\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020(0'2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010-R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0004008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00101¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/a1d;", "", "<init>", "()V", "", "cacheKey", "", TypedValues.CycleType.S_WAVE_PERIOD, "Lcom/google/protobuf/ByteString;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;I)Lcom/google/protobuf/ByteString;", "k", "key", "data", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/google/protobuf/ByteString;)V", "d", "(Ljava/lang/String;)Lcom/google/protobuf/ByteString;", "o", TtmlNode.TAG_P, "n", "(Ljava/lang/String;)V", "", "b", "(Ljava/lang/String;)Z", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "sbn", "g", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Ljava/lang/String;", "forceGetLarge", "Landroid/graphics/Bitmap;", "j", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Z)Landroid/graphics/Bitmap;", "packageName", "e", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/aiunit/vision/kz9;", "map", HttpHeaders.METHOD, "f", "(Ljava/lang/String;Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;I)Lcom/google/protobuf/ByteString;", "Ljava/util/concurrent/ConcurrentHashMap;", "mIconCaches", "mSmallIconCaches", "Ljava/util/concurrent/ConcurrentSkipListSet;", "Ljava/util/concurrent/ConcurrentSkipListSet;", "mFluidIconCaches", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a1d {

    @NotNull
    public static final a1d a = new a1d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, IconCache> mIconCaches = new ConcurrentHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, IconCache> mSmallIconCaches = new ConcurrentHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentSkipListSet<String> mFluidIconCaches = new ConcurrentSkipListSet<>();

    public static /* synthetic */ ByteString i(a1d a1dVar, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1800000;
        }
        return a1dVar.h(str, i);
    }

    public static /* synthetic */ ByteString l(a1d a1dVar, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1800000;
        }
        return a1dVar.k(str, i);
    }

    public final void a() {
        f2b.o("NTF_TransportIconHolder", "clearIconCache");
        mIconCaches.clear();
        mSmallIconCaches.clear();
        mFluidIconCaches.clear();
    }

    public final boolean b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return mFluidIconCaches.contains(key);
    }

    public final void c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f2b.o("NTF_TransportIconHolder", "deleteIconCache: delete icon cache, " + key);
        mIconCaches.remove(key);
        mSmallIconCaches.remove(key);
    }

    @Nullable
    public final ByteString d(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        IconCache iconCache = mIconCaches.get(key);
        if (iconCache != null) {
            return iconCache.getData();
        }
        return null;
    }

    @Nullable
    public final Bitmap e(@NotNull String packageName) throws PackageManager.NameNotFoundException {
        Drawable applicationIcon;
        List<String> listK;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        f2b.o("NTF_TransportIconHolder", "getBitmap: packageName=" + packageName);
        try {
            Drawable applicationIcon2 = jf8.a().getApplicationContext().getPackageManager().getApplicationIcon(packageName);
            Intrinsics.checkNotNullExpressionValue(applicationIcon2, "getApplicationIcon(...)");
            return DrawableKt.toBitmap(applicationIcon2, applicationIcon2.getIntrinsicWidth(), applicationIcon2.getIntrinsicHeight(), null);
        } catch (Exception e) {
            f2b.g("NTF_TransportIconHolder", "getIconBitmap: " + e.getMessage());
            qyc qycVar = qyc.a;
            if (!qycVar.g(packageName) || (listK = qycVar.k()) == null) {
                applicationIcon = null;
            } else {
                Iterator<String> it = listK.iterator();
                applicationIcon = null;
                while (it.hasNext()) {
                    try {
                        applicationIcon = jf8.a().getPackageManager().getApplicationIcon(it.next());
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if (applicationIcon != null) {
                        break;
                    }
                }
            }
            if (applicationIcon != null) {
                return DrawableKt.toBitmap(applicationIcon, applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), null);
            }
            return null;
        }
    }

    public final ByteString f(String cacheKey, ConcurrentHashMap<String, IconCache> map, String method, int period) {
        if (map.containsKey(cacheKey)) {
            IconCache iconCache = map.get(cacheKey);
            long time = iconCache != null ? iconCache.getTime() : 0L;
            if (time == 0) {
                f2b.o("NTF_TransportIconHolder", method + ": key=" + cacheKey + ", cache invalid");
                return null;
            }
            if (System.currentTimeMillis() - time > period) {
                f2b.o("NTF_TransportIconHolder", method + ": key=" + cacheKey + ", cache invalid");
                return null;
            }
            IconCache iconCache2 = map.get(cacheKey);
            ByteString data = iconCache2 != null ? iconCache2.getData() : null;
            if (data != null) {
                f2b.o("NTF_TransportIconHolder", method + ": key=" + cacheKey + ", cache effective");
                return data;
            }
        }
        f2b.o("NTF_TransportIconHolder", method + ": key=" + cacheKey + ", no cache");
        return null;
    }

    @NotNull
    public final String g(@NotNull HealthNotificationBean sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        return sbn.getKey();
    }

    @Nullable
    public final ByteString h(@NotNull String cacheKey, int period) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        return f(cacheKey, mIconCaches, "getIconCache", period);
    }

    @NotNull
    public final Bitmap j(@NotNull HealthNotificationBean sbn, boolean forceGetLarge) throws PackageManager.NameNotFoundException {
        Icon largeIconBitmap;
        Drawable drawableLoadDrawable;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        String packageName = sbn.getPackageName();
        f2b.o("NTF_TransportIconHolder", "getIconBitmap: packageName=" + sbn.getPackageName());
        Context applicationContext = jf8.a().getApplicationContext();
        if ((forceGetLarge || qyc.a.h(packageName)) && (largeIconBitmap = sbn.getLargeIconBitmap()) != null && (drawableLoadDrawable = largeIconBitmap.loadDrawable(applicationContext)) != null) {
            return DrawableKt.toBitmap(drawableLoadDrawable, drawableLoadDrawable.getIntrinsicWidth(), drawableLoadDrawable.getIntrinsicHeight(), null);
        }
        Bitmap bitmapE = e(packageName);
        if (bitmapE != null) {
            return bitmapE;
        }
        Drawable drawable = ContextCompat.getDrawable(applicationContext, com.heytap.health.watch.notification.impl.R$drawable.notification_app_default);
        Intrinsics.checkNotNull(drawable);
        return DrawableKt.toBitmap(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
    }

    @Nullable
    public final ByteString k(@NotNull String cacheKey, int period) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        return f(cacheKey, mSmallIconCaches, "getSmallIconCache", period);
    }

    public final void m(@NotNull String key, @NotNull ByteString data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        mIconCaches.put(key, new IconCache(System.currentTimeMillis(), data));
    }

    public final void n(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        mFluidIconCaches.add(key);
    }

    public final void o(@NotNull String cacheKey, @NotNull ByteString data) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(data, "data");
        f2b.o("NTF_TransportIconHolder", "putIconCache: update icon cache, " + cacheKey);
        ConcurrentHashMap<String, IconCache> concurrentHashMap = mIconCaches;
        concurrentHashMap.remove(cacheKey);
        concurrentHashMap.put(cacheKey, new IconCache(System.currentTimeMillis(), data));
    }

    public final void p(@NotNull String cacheKey, @NotNull ByteString data) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(data, "data");
        f2b.o("NTF_TransportIconHolder", "putSmallIconCache: update icon cache, " + cacheKey);
        ConcurrentHashMap<String, IconCache> concurrentHashMap = mSmallIconCaches;
        concurrentHashMap.remove(cacheKey);
        concurrentHashMap.put(cacheKey, new IconCache(System.currentTimeMillis(), data));
    }
}
