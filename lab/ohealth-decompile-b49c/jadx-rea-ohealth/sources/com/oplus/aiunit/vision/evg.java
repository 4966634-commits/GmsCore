package com.oplus.aiunit.vision;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\b\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/os/IInterface;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/m0b;", "", "tag", "Lkotlin/Function1;", "", "block", "b", "(Lcom/oplus/aiunit/vision/m0b;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "device_manager_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteCallbackExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteCallbackExt.kt\ncom/heytap/health/devicemanagerimpl/util/RemoteCallbackExtKt\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,40:1\n18#2,8:41\n*S KotlinDebug\n*F\n+ 1 RemoteCallbackExt.kt\ncom/heytap/health/devicemanagerimpl/util/RemoteCallbackExtKt\n*L\n25#1:41,8\n*E\n"})
/* loaded from: classes10.dex */
public final class evg {
    public static final <T extends IInterface> void b(@NotNull m0b<T> m0bVar, @NotNull String tag, @NotNull final Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(m0bVar, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            m0bVar.writeLock();
            try {
                try {
                    int iBeginBroadcast = m0bVar.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        final T broadcastItem = m0bVar.getBroadcastItem(i);
                        kn4.a(tag, broadcastItem, new Function0() { // from class: com.oplus.aiunit.vision.dvg
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return evg.c(block, broadcastItem);
                            }
                        });
                    }
                } catch (RemoteException e) {
                    gp4.b("RemoveCallbackExt", tag + " error " + e.getMessage());
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                m0bVar.finishBroadcast();
            }
        } finally {
            m0bVar.writeUnLock();
        }
    }

    public static final Unit c(Function1 function1, IInterface iInterface) {
        Intrinsics.checkNotNull(iInterface);
        function1.invoke(iInterface);
        return Unit.INSTANCE;
    }
}
