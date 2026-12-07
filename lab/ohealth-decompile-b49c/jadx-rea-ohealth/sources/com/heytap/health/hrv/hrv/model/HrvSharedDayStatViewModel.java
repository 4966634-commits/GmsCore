package com.heytap.health.hrv.hrv.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ej9;
import com.oplus.aiunit.vision.ix3;
import com.oplus.aiunit.vision.ocd;
import io.reactivex.rxjava3.disposables.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "ssoId", "", "r", "(Ljava/lang/String;)V", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", TtmlNode.TAG_P, "(Lcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/ocd;", "o", "Lcom/oplus/aiunit/vision/ej9;", "j", "Lcom/oplus/aiunit/vision/ej9;", "repository", "k", "Lcom/oplus/aiunit/vision/ocd;", "dayStatObservable", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "boundHrvDataType", "Lio/reactivex/rxjava3/disposables/a;", CmcdData.OBJECT_TYPE_MANIFEST, "Lio/reactivex/rxjava3/disposables/a;", "connectDisposable", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvSharedDayStatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvSharedDayStatViewModel.kt\ncom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
/* loaded from: classes10.dex */
public final class HrvSharedDayStatViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ej9 repository = new ej9(null, 1, null);

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public ocd<List<PhysicalMentalStat>> dayStatObservable;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public HrvDataType boundHrvDataType;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public a connectDisposable;

    public final void o() {
        a aVar = this.connectDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.connectDisposable = null;
        this.dayStatObservable = null;
        this.boundHrvDataType = null;
    }

    @NotNull
    public final synchronized ocd<List<PhysicalMentalStat>> p(@NotNull HrvDataType hrvDataType) {
        try {
            Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
            if (this.boundHrvDataType != hrvDataType) {
                o();
                this.boundHrvDataType = hrvDataType;
            }
            ocd<List<PhysicalMentalStat>> ocdVar = this.dayStatObservable;
            if (ocdVar != null) {
                return ocdVar;
            }
            ix3<List<PhysicalMentalStat>> ix3VarT0 = this.repository.c(SlicePageUtil.CHART_DETAILS_START_TIME, System.currentTimeMillis(), 4, hrvDataType).t0(1);
            Intrinsics.checkNotNullExpressionValue(ix3VarT0, "replay(...)");
            a aVarF1 = ix3VarT0.f1();
            this.connectDisposable = aVarF1;
            Intrinsics.checkNotNull(aVarF1);
            n(aVarF1);
            this.dayStatObservable = ix3VarT0;
            return ix3VarT0;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void r(@Nullable String ssoId) {
        if (ssoId == null) {
            ssoId = bm.a().getSsoid();
        }
        if (Intrinsics.areEqual(this.repository.getMSsoId(), ssoId)) {
            return;
        }
        ej9 ej9Var = this.repository;
        Intrinsics.checkNotNull(ssoId);
        ej9Var.e(ssoId);
        o();
    }
}
