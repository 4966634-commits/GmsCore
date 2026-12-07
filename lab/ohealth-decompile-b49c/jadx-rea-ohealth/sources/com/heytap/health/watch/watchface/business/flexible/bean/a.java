package com.heytap.health.watch.watchface.business.flexible.bean;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.utils.DeepCloneUtils;
import com.oplus.aiunit.vision.jf8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/bean/a;", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "<init>", "()V", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "dataList", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a extends b {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @NotNull
    public static final List<ComplicationSummaryBean> d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<ComplicationSummaryBean> dataList;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/bean/a$a;", "", "<init>", "()V", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "DEFAULT_CONFIG_COMPLICATION", "Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.flexible.bean.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<ComplicationSummaryBean> a() {
            return a.d;
        }

        public Companion() {
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        String string = jf8.a().getString(R$string.watch_face_complication_top_left);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(new ComplicationSummaryBean(string, 100, 13, null, 0, 24, null));
        String string2 = jf8.a().getString(R$string.watch_face_complication_top_right);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(new ComplicationSummaryBean(string2, 101, 14, null, 0, 24, null));
        String string3 = jf8.a().getString(R$string.watch_face_complication_bottom_left);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new ComplicationSummaryBean(string3, 102, 15, null, 0, 24, null));
        String string4 = jf8.a().getString(R$string.watch_face_complication_bottom_right);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(new ComplicationSummaryBean(string4, 103, 16, null, 0, 24, null));
        d = arrayList;
    }

    public a() {
        super("tag_album_complication");
        ArrayList arrayListB = DeepCloneUtils.b(d, ComplicationSummaryBean.class);
        Intrinsics.checkNotNullExpressionValue(arrayListB, "deepCopyList(...)");
        this.dataList = arrayListB;
    }

    @NotNull
    public final List<ComplicationSummaryBean> b() {
        return this.dataList;
    }
}
