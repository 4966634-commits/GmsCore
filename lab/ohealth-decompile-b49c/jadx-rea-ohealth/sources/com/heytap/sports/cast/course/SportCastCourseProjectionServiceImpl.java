package com.heytap.sports.cast.course;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.sport.services.SportCastCourseProjectionService;
import com.heytap.sports.cast.course.SportCastCourseProjectionServiceImpl;
import com.heytap.sports.cast.watch.course.CourseProjectionSessionStore;
import com.heytap.sports.cast.watch.ipc.ICourseWatchOverlayCallback;
import com.heytap.sports.cast.watch.ipc.a;
import com.oplus.aiunit.vision.CourseWatchOverlayUiState;
import com.oplus.aiunit.vision.d94;
import com.oplus.aiunit.vision.f94;
import com.oplus.aiunit.vision.t2k;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sport_cast/SportCastCourseProjectionService")
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/heytap/sports/cast/course/SportCastCourseProjectionServiceImpl;", "Lcom/heytap/health/sport/services/SportCastCourseProjectionService;", "<init>", "()V", "", "k4", "", "l4", "()Z", "Lkotlin/Function0;", "block", "m4", "(Lkotlin/jvm/functions/Function0;)V", "J", "Lcom/oplus/aiunit/vision/g94;", "state", "i4", "(Lcom/oplus/aiunit/vision/g94;)V", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/t2k;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/t2k;", "mainScope", "", "j", "Ljava/lang/String;", "courseProjectionToken", "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore;", "k", "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore;", "sessions", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/oplus/aiunit/vision/f94;", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/concurrent/CopyOnWriteArraySet;", "overlayObservers", "Lcom/heytap/sports/cast/watch/ipc/ICourseWatchOverlayCallback;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/cast/watch/ipc/ICourseWatchOverlayCallback;", "overlayTransportCallback", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastCourseProjectionServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastCourseProjectionServiceImpl.kt\ncom/heytap/sports/cast/course/SportCastCourseProjectionServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n1869#2,2:348\n*S KotlinDebug\n*F\n+ 1 SportCastCourseProjectionServiceImpl.kt\ncom/heytap/sports/cast/course/SportCastCourseProjectionServiceImpl\n*L\n161#1:348,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCastCourseProjectionServiceImpl implements SportCastCourseProjectionService {
    public static final int o = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String courseProjectionToken;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public ICourseWatchOverlayCallback overlayTransportCallback;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final t2k mainScope = new t2k(null, 1, 0 == true ? 1 : 0);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final CourseProjectionSessionStore sessions = new CourseProjectionSessionStore();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArraySet<f94> overlayObservers = new CopyOnWriteArraySet<>();

    public static final Unit j4(SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl, CourseWatchOverlayUiState courseWatchOverlayUiState) {
        Iterator<T> it = sportCastCourseProjectionServiceImpl.overlayObservers.iterator();
        while (it.hasNext()) {
            ((f94) it.next()).a(courseWatchOverlayUiState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m4(Function0<Unit> block) {
        this.mainScope.c(block);
    }

    public boolean J() {
        return a.o(a.a, null, false, 3, null);
    }

    public final void i4(@NotNull final CourseWatchOverlayUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        m4(new Function0() { // from class: com.oplus.aiunit.vision.g0k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastCourseProjectionServiceImpl.j4(this.i, state);
            }
        });
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    public final void k4() {
        if (this.overlayTransportCallback != null) {
            return;
        }
        ICourseWatchOverlayCallback.Stub stub = new ICourseWatchOverlayCallback.Stub() { // from class: com.heytap.sports.cast.course.SportCastCourseProjectionServiceImpl$ensureOverlayTransportCallback$cb$1
            @Override // com.heytap.sports.cast.watch.ipc.ICourseWatchOverlayCallback
            public void onOverlayUpdate(Bundle overlay) {
                this.this$0.i4(d94.a.a(overlay));
            }
        };
        if (a.a.q(stub)) {
            this.overlayTransportCallback = stub;
        }
    }

    public final boolean l4() {
        return false;
    }
}
