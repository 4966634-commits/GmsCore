package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.services.PhoneSportFloatWindowResult;
import com.heytap.sports.cast.phone.PhoneSportOverlayAddResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/kge;", "", "Lcom/oplus/aiunit/vision/lge;", "port", "<init>", "(Lcom/oplus/aiunit/vision/lge;)V", "", "isActive", "", "sessionGeneration", "Lcom/heytap/health/sport/services/PhoneSportFloatWindowResult;", "d", "(ZJ)Lcom/heytap/health/sport/services/PhoneSportFloatWindowResult;", "b", "()Z", "e", "c", "windowMayExist", "subscriptionMayExist", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZ)V", "Lcom/oplus/aiunit/vision/lge;", "Z", "showing", "windowNeedsCleanup", "dataSubscribed", "Ljava/lang/Long;", "committedSessionGeneration", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportFloatSurfaceCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportFloatSurfaceCoordinator.kt\ncom/heytap/sports/cast/phone/PhoneSportFloatSurfaceCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
/* loaded from: classes7.dex */
public final class kge {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final lge port;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile boolean showing;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean windowNeedsCleanup;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean dataSubscribed;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Long committedSessionGeneration;

    public kge(@NotNull lge port) {
        Intrinsics.checkNotNullParameter(port, "port");
        this.port = port;
    }

    public final void a(boolean windowMayExist, boolean subscriptionMayExist) {
        Object objM4889constructorimpl;
        boolean zBooleanValue;
        if (windowMayExist) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(this.port.a()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = bool;
            }
            zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (subscriptionMayExist) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                this.port.b();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }
        this.dataSubscribed = false;
        if (!zBooleanValue) {
            this.showing = true;
            this.windowNeedsCleanup = true;
            try {
                Result.Companion companion5 = Result.INSTANCE;
                this.port.c(true);
                Result.m4889constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th3));
                return;
            }
        }
        this.showing = false;
        this.windowNeedsCleanup = false;
        this.committedSessionGeneration = null;
        try {
            Result.Companion companion7 = Result.INSTANCE;
            this.port.c(false);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th4));
        }
    }

    public final synchronized boolean b() {
        Object objM4889constructorimpl;
        boolean zBooleanValue;
        if (!this.showing && !this.windowNeedsCleanup && !this.dataSubscribed) {
            return true;
        }
        boolean z = this.showing || this.windowNeedsCleanup;
        boolean z2 = this.dataSubscribed;
        if (z) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(this.port.a()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = bool;
            }
            zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!zBooleanValue) {
            this.showing = true;
            this.windowNeedsCleanup = true;
            return false;
        }
        this.showing = false;
        this.windowNeedsCleanup = false;
        if (!z2) {
            this.dataSubscribed = false;
            this.committedSessionGeneration = null;
            Result.Companion companion3 = Result.INSTANCE;
            this.port.c(false);
            Result.m4889constructorimpl(Unit.INSTANCE);
            return true;
        }
        try {
            Result.Companion companion4 = Result.INSTANCE;
            this.port.b();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion5 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        this.dataSubscribed = false;
        this.committedSessionGeneration = null;
        try {
            Result.Companion companion32 = Result.INSTANCE;
            this.port.c(false);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        return true;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowing() {
        return this.showing;
    }

    @NotNull
    public final synchronized PhoneSportFloatWindowResult d(boolean isActive, long sessionGeneration) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Object objM4889constructorimpl3;
        Long l;
        if (!isActive) {
            return PhoneSportFloatWindowResult.NOT_ACTIVE;
        }
        if (this.showing && this.dataSubscribed && (l = this.committedSessionGeneration) != null && l.longValue() == sessionGeneration) {
            return PhoneSportFloatWindowResult.SHOWN;
        }
        if ((this.showing || this.windowNeedsCleanup || this.dataSubscribed) && !b()) {
            return PhoneSportFloatWindowResult.FAILED;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(this.port.f()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        if (!((Boolean) objM4889constructorimpl).booleanValue()) {
            return PhoneSportFloatWindowResult.PERMISSION_REQUIRED;
        }
        try {
            this.port.e();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(this.port.g());
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        PhoneSportOverlayAddResult phoneSportOverlayAddResult = PhoneSportOverlayAddResult.FAILED;
        if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
            objM4889constructorimpl2 = phoneSportOverlayAddResult;
        }
        if (((PhoneSportOverlayAddResult) objM4889constructorimpl2) == phoneSportOverlayAddResult) {
            a(true, false);
            return PhoneSportFloatWindowResult.FAILED;
        }
        this.windowNeedsCleanup = true;
        try {
            objM4889constructorimpl3 = Result.m4889constructorimpl(Boolean.valueOf(this.port.d()));
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.INSTANCE;
            objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th4));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl3)) {
            objM4889constructorimpl3 = bool2;
        }
        if (!((Boolean) objM4889constructorimpl3).booleanValue()) {
            a(true, true);
            return PhoneSportFloatWindowResult.FAILED;
        }
        this.dataSubscribed = true;
        this.showing = true;
        this.committedSessionGeneration = Long.valueOf(sessionGeneration);
        try {
            this.port.c(true);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th5));
        }
        return PhoneSportFloatWindowResult.SHOWN;
    }

    public final boolean e() {
        if (!b()) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            this.port.h();
            Result.m4889constructorimpl(Unit.INSTANCE);
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
            return true;
        }
    }
}
