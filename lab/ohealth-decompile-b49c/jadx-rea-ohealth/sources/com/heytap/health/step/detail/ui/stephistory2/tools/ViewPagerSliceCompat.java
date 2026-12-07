package com.heytap.health.step.detail.ui.stephistory2.tools;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.view.OnPageChangeCallback;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\u0018\u0000 \u000b2\u00020\u0001:\u0003\u0013\u001b\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010 \u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001e\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001c\u001a\u0004\b!\u0010\"\"\u0004\b&\u0010$R\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b%\u0010\"\"\u0004\b'\u0010$¨\u0006("}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat;", "", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$c;", "sliceListener", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;", "dateTransfer", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$c;Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroidx/viewpager2/widget/ViewPager2;)V", "", "curIndex", "patchStartIndex", "patchEndIndex", "j", "(III)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$c;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$c;", "b", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;", "e", "()Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;", "c", "I", "allEndIndex", "d", "patchSize", "allStartIndex", "f", "()I", "k", "(I)V", "g", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ViewPagerSliceCompat {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final c sliceListener;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b dateTransfer;

    /* renamed from: c, reason: from kotlin metadata */
    public final int allEndIndex;

    /* renamed from: d, reason: from kotlin metadata */
    public final int patchSize;

    /* renamed from: e, reason: from kotlin metadata */
    public final int allStartIndex;

    /* renamed from: f, reason: from kotlin metadata */
    public int curIndex;

    /* renamed from: g, reason: from kotlin metadata */
    public int patchEndIndex;

    /* renamed from: h, reason: from kotlin metadata */
    public int patchStartIndex;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;", "", "", CityBean.POS, "Ljava/time/LocalDate;", "S", "(I)Ljava/time/LocalDate;", "date", "k", "(Ljava/time/LocalDate;)I", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        @NotNull
        LocalDate S(int pos);

        int k(@NotNull LocalDate date);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$c;", "", "", "H", "()I", ExifInterface.LONGITUDE_EAST, "startPos", "endPos", "", "Q", "(II)V", "j", "Ljava/time/LocalDate;", "startDate", "endDate", "g", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "w", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        int E();

        int H();

        default void Q(int startPos, int endPos) {
        }

        default void g(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
        }

        default void j(int startPos, int endPos) {
        }

        default void w(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
        }
    }

    public ViewPagerSliceCompat(@NotNull c sliceListener, @NotNull b dateTransfer) {
        Intrinsics.checkNotNullParameter(sliceListener, "sliceListener");
        Intrinsics.checkNotNullParameter(dateTransfer, "dateTransfer");
        this.sliceListener = sliceListener;
        this.dateTransfer = dateTransfer;
        int iH = sliceListener.H();
        int i = iH - 1;
        this.allEndIndex = i;
        int iE = sliceListener.E();
        this.patchSize = iE;
        this.curIndex = i;
        this.patchEndIndex = iH - 2;
        this.patchStartIndex = i - iE;
    }

    /* renamed from: d, reason: from getter */
    public final int getCurIndex() {
        return this.curIndex;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final b getDateTransfer() {
        return this.dateTransfer;
    }

    /* renamed from: f, reason: from getter */
    public final int getPatchEndIndex() {
        return this.patchEndIndex;
    }

    /* renamed from: g, reason: from getter */
    public final int getPatchStartIndex() {
        return this.patchStartIndex;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final c getSliceListener() {
        return this.sliceListener;
    }

    public final void i(@NotNull final ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        f2b.o("StepDetailViewPagerCompat", "allDataSize:" + (this.allEndIndex + 1) + ", patchSize:" + this.patchSize);
        viewPager2.registerOnPageChangeCallback(new OnPageChangeCallback(viewPager2) { // from class: com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat$initSliceCompat$1
            @Override // com.heytap.health.base.view.OnPageChangeCallback, androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                f2b.o("StepDetailViewPagerCompat", "param:(" + this.getCurIndex() + ", [" + this.getPatchStartIndex() + Consistents.SPLIT_DOS + this.getPatchEndIndex() + "], [" + this.allStartIndex + Consistents.SPLIT_DOS + this.allEndIndex + "]");
                this.k(position);
                if (this.getCurIndex() == this.getPatchEndIndex() && this.getCurIndex() != this.allEndIndex) {
                    int curIndex = this.getCurIndex() + 1;
                    int iCoerceAtMost = RangesKt.coerceAtMost((this.patchSize + curIndex) - 1, this.allEndIndex);
                    if (this.getDateTransfer() != null) {
                        this.getSliceListener().w(this.getDateTransfer().S(curIndex), this.getDateTransfer().S(iCoerceAtMost));
                    } else {
                        this.getSliceListener().j(curIndex, iCoerceAtMost);
                    }
                    this.l(iCoerceAtMost);
                    return;
                }
                if (this.getCurIndex() != this.getPatchStartIndex() || this.getCurIndex() == this.allStartIndex) {
                    return;
                }
                int curIndex2 = this.getCurIndex() - 1;
                int iCoerceAtLeast = RangesKt.coerceAtLeast((curIndex2 - this.patchSize) + 1, this.allStartIndex);
                if (this.getDateTransfer() != null) {
                    this.getSliceListener().g(this.getDateTransfer().S(iCoerceAtLeast), this.getDateTransfer().S(curIndex2));
                } else {
                    this.getSliceListener().Q(iCoerceAtLeast, curIndex2);
                }
                this.m(iCoerceAtLeast);
            }
        });
    }

    public final void j(int curIndex, int patchStartIndex, int patchEndIndex) {
        this.curIndex = curIndex;
        this.patchEndIndex = patchEndIndex;
        this.patchStartIndex = patchStartIndex;
    }

    public final void k(int i) {
        this.curIndex = i;
    }

    public final void l(int i) {
        this.patchEndIndex = i;
    }

    public final void m(int i) {
        this.patchStartIndex = i;
    }
}
