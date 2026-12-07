package com.heytap.sports.cast.watch.reverse;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.sport.services.SportCastReverseStartService;
import com.heytap.sports.cast.watch.reverse.SportCastReverseStartServiceImpl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.l2k;
import com.oplus.aiunit.vision.t2k;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sport_cast/SportCastReverseStartService")
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0017\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/SportCastReverseStartServiceImpl;", "Lcom/heytap/health/sport/services/SportCastReverseStartService;", "<init>", "()V", "Lkotlin/Function0;", "", "block", "f4", "(Lkotlin/jvm/functions/Function0;)V", "", "J", "()Z", "Landroid/content/Context;", "context", "", "endpoint", "sportMode", "goalType", "goalValue", "", "courseId", "Lcom/oplus/aiunit/vision/l2k;", "callback", "j1", "(Landroid/content/Context;IIIILjava/lang/String;Lcom/oplus/aiunit/vision/l2k;)V", "init", "(Landroid/content/Context;)V", "e4", "Lcom/oplus/aiunit/vision/t2k;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/t2k;", "mainScope", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastReverseStartServiceImpl implements SportCastReverseStartService {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final t2k mainScope = new t2k(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: Access modifiers changed from: private */
    public final void f4(Function0<Unit> block) {
        this.mainScope.c(block);
    }

    public static final Unit g4(int i, int i2, int i3, int i4, String str, l2k l2kVar, SportCastReverseStartServiceImpl sportCastReverseStartServiceImpl, Context context) {
        f2b.o("SportCastReverseStartSvc", "startReverse via transport: endpoint=" + i + ", sportMode=" + i2 + ", goalType=" + i3);
        if (!com.heytap.sports.cast.watch.ipc.a.a.D(i, i2, i3, i4, str, new SportCastReverseStartServiceImpl$startReverse$1$sent$1(sportCastReverseStartServiceImpl, l2kVar, context), (64 & 64) != 0 ? null : null) && l2kVar != null) {
            l2kVar.onFailed(2, new int[]{1, 2});
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.sport.services.SportCastReverseStartService
    public boolean J() {
        return com.heytap.sports.cast.watch.ipc.a.o(com.heytap.sports.cast.watch.ipc.a.a, null, false, 1, null);
    }

    public final void e4(Context context) {
        try {
            u1.c().a("/sport_cast/SportRealTimeActivity").navigation(context);
            f2b.o("SportCastReverseStartSvc", "openRealtimePage after reverse start snapshot");
        } catch (Exception e) {
            f2b.g("SportCastReverseStartSvc", "openRealtimePage failed: " + e.getMessage());
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.sport.services.SportCastReverseStartService
    public void j1(@NotNull final Context context, final int endpoint, final int sportMode, final int goalType, final int goalValue, @Nullable final String courseId, @Nullable final l2k callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        f4(new Function0() { // from class: com.oplus.aiunit.vision.m2k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastReverseStartServiceImpl.g4(endpoint, sportMode, goalType, goalValue, courseId, callback, this, context);
            }
        });
    }
}
