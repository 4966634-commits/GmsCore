package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewViewHolder;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u000fJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0015R\u001c\u0010#\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0004\"\u0004\b\"\u0010\u0015¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/mym;", "", "", "c", "()I", "position", "Lcom/oplus/aiunit/vision/azm;", "getItem", "(I)Lcom/oplus/aiunit/vision/azm;", "r", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "o", "(I)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "", "e", "()Ljava/util/Set;", "payload", "", "d", "(ILjava/lang/Object;)V", "onPageSelected", "(I)V", "Lcom/oplus/aiunit/vision/oqo;", "plan", "", "reason", TtmlNode.TAG_P, "(ILcom/oplus/aiunit/vision/oqo;Ljava/lang/String;)V", "", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", CmcdData.STREAMING_FORMAT_HLS, "g", "b", "selectedPage", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface mym {
    static /* synthetic */ void m(mym mymVar, int i, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyAdapterItemChanged");
        }
        if ((i2 & 2) != 0) {
            obj = null;
        }
        mymVar.d(i, obj);
    }

    int a(int position);

    void b(int i);

    int c();

    void d(int position, @Nullable Object payload);

    @NotNull
    Set<TemplatePreviewViewHolder> e();

    @NotNull
    Set<Integer> f();

    /* renamed from: g */
    int getSelectedPageInternal();

    @NotNull
    TemplatePreviewFrame getItem(int position);

    void h(int position);

    @Nullable
    TemplatePreviewViewHolder o(int position);

    void onPageSelected(int position);

    void p(int position, @NotNull VpRefreshPlan plan, @NotNull String reason);

    @Nullable
    TemplatePreviewFrame r(int position);
}
