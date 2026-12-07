package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.cardiovascular.bean.BottomUIState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\t\u000bB\u001f\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/vz2;", "", "", "Lcom/oplus/aiunit/vision/up9;", "cardList", "Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "bottomUIState", "<init>", "(Ljava/util/List;Lcom/heytap/health/cardiovascular/bean/BottomUIState;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "()Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "setBottomUIState", "(Lcom/heytap/health/cardiovascular/bean/BottomUIState;)V", "Lcom/oplus/aiunit/vision/vz2$a;", "Lcom/oplus/aiunit/vision/vz2$b;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class vz2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<up9> cardList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public BottomUIState bottomUIState;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/vz2$a;", "Lcom/oplus/aiunit/vision/vz2;", "", "support60s", "", "Lcom/oplus/aiunit/vision/up9;", "cardList", "Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "bottomUIState", "<init>", "(ZLjava/util/List;Lcom/heytap/health/cardiovascular/bean/BottomUIState;)V", "c", "Z", "getSupport60s", "()Z", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends vz2 {

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean support60s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, @NotNull List<up9> cardList, @NotNull BottomUIState bottomUIState) {
            super(cardList, bottomUIState, null);
            Intrinsics.checkNotNullParameter(cardList, "cardList");
            Intrinsics.checkNotNullParameter(bottomUIState, "bottomUIState");
            this.support60s = z;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/vz2$b;", "Lcom/oplus/aiunit/vision/vz2;", "", "Lcom/oplus/aiunit/vision/up9;", "cardList", "Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "bottomUIState", "<init>", "(Ljava/util/List;Lcom/heytap/health/cardiovascular/bean/BottomUIState;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends vz2 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull List<up9> cardList, @NotNull BottomUIState bottomUIState) {
            super(cardList, bottomUIState, null);
            Intrinsics.checkNotNullParameter(cardList, "cardList");
            Intrinsics.checkNotNullParameter(bottomUIState, "bottomUIState");
        }
    }

    public /* synthetic */ vz2(List list, BottomUIState bottomUIState, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, bottomUIState);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BottomUIState getBottomUIState() {
        return this.bottomUIState;
    }

    @NotNull
    public final List<up9> b() {
        return this.cardList;
    }

    public vz2(List<up9> list, BottomUIState bottomUIState) {
        this.cardList = list;
        this.bottomUIState = bottomUIState;
    }
}
