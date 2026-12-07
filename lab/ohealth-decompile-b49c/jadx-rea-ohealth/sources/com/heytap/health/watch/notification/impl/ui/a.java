package com.heytap.health.watch.notification.impl.ui;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.notification.impl.R$drawable;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.MainIconCache;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qyc;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/a;", "", "<init>", "()V", "", "packageName", "Lcom/heytap/health/watch/notification/impl/ui/a$a;", "callback", "", "c", "(Ljava/lang/String;Lcom/heytap/health/watch/notification/impl/ui/a$a;)V", "Landroid/graphics/drawable/Drawable;", "b", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/aiunit/vision/b8b;", "Ljava/util/concurrent/ConcurrentHashMap;", "mIconCache", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationMainIconHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationMainIconHolder.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationMainIconHolder\n+ 2 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,96:1\n28#2:97\n28#2:98\n28#2:99\n*S KotlinDebug\n*F\n+ 1 NotificationMainIconHolder.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationMainIconHolder\n*L\n58#1:97\n81#1:98\n88#1:99\n*E\n"})
/* loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, MainIconCache> mIconCache = new ConcurrentHashMap<>();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/a$a;", "", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/drawable/Drawable;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.ui.a$a, reason: collision with other inner class name */
    public interface InterfaceC0417a {
        void a(@NotNull Drawable drawable);
    }

    public static final void d(String str, InterfaceC0417a interfaceC0417a) throws PackageManager.NameNotFoundException {
        Drawable drawableB = a.b(str);
        if (drawableB != null) {
            mIconCache.put(str, new MainIconCache(System.currentTimeMillis(), drawableB));
            interfaceC0417a.a(drawableB);
        }
    }

    public final Drawable b(String packageName) throws PackageManager.NameNotFoundException {
        Drawable applicationIcon;
        List<String> listK;
        Context applicationContext = jf8.a().getApplicationContext();
        int iA = oth.a(applicationContext, 36.0f);
        try {
            Drawable applicationIcon2 = applicationContext.getPackageManager().getApplicationIcon(packageName);
            Intrinsics.checkNotNullExpressionValue(applicationIcon2, "getApplicationIcon(...)");
            Bitmap bitmap = DrawableKt.toBitmap(applicationIcon2, iA, iA, null);
            Resources resources = jf8.a().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
            mIconCache.put(packageName, new MainIconCache(System.currentTimeMillis(), bitmapDrawable));
            return bitmapDrawable;
        } catch (Exception e) {
            f2b.g("NTF_MainIconHolder", "getIconBitmap: " + e.getMessage());
            qyc qycVar = qyc.a;
            if (!qycVar.g(packageName) || (listK = qycVar.k()) == null) {
                applicationIcon = null;
            } else {
                Iterator<String> it = listK.iterator();
                applicationIcon = null;
                while (it.hasNext()) {
                    try {
                        applicationIcon = applicationContext.getPackageManager().getApplicationIcon(it.next());
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if (applicationIcon != null) {
                        break;
                    }
                }
            }
            if (applicationIcon != null) {
                Bitmap bitmap2 = DrawableKt.toBitmap(applicationIcon, iA, iA, null);
                Resources resources2 = jf8.a().getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources2, bitmap2);
                mIconCache.put(packageName, new MainIconCache(System.currentTimeMillis(), bitmapDrawable2));
                return bitmapDrawable2;
            }
            Drawable drawable = AppCompatResources.getDrawable(applicationContext, R$drawable.notification_app_default);
            Intrinsics.checkNotNull(drawable);
            Bitmap bitmap3 = DrawableKt.toBitmap(drawable, iA, iA, null);
            Resources resources3 = jf8.a().getResources();
            Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
            return new BitmapDrawable(resources3, bitmap3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@NotNull final String packageName, @NotNull final InterfaceC0417a callback) {
        Drawable data;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, MainIconCache> concurrentHashMap = mIconCache;
        if (concurrentHashMap.containsKey(packageName)) {
            MainIconCache mainIconCache = concurrentHashMap.get(packageName);
            Intrinsics.checkNotNull(mainIconCache, "null cannot be cast to non-null type com.heytap.health.watch.notification.impl.ui.MainIconCache");
            MainIconCache mainIconCache2 = mainIconCache;
            data = System.currentTimeMillis() - mainIconCache2.getTime() < 21600000 ? mainIconCache2.getData() : null;
        }
        if (data != null) {
            callback.a(data);
        }
        if (data == null) {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.wyc
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    com.heytap.health.watch.notification.impl.ui.a.d(packageName, callback);
                }
            });
        }
    }
}
