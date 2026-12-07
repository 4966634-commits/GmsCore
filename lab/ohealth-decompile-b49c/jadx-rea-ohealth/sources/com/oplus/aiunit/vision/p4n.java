package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewViewHolder;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH&¢\u0006\u0004\b\u0016\u0010\u0011J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH&¢\u0006\u0004\b\u0017\u0010\u0011J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00190\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u000fH&¢\u0006\u0004\b \u0010!J)\u0010#\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000bH&¢\u0006\u0004\b#\u0010$R\u001c\u0010(\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0004\"\u0004\b&\u0010'R\u001e\u0010.\u001a\u0004\u0018\u00010)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/p4n;", "", "", "c", "()I", "position", "", "n", "(I)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "Lcom/oplus/aiunit/vision/azm;", "getItem", "(I)Lcom/oplus/aiunit/vision/azm;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "e", "()Ljava/util/Set;", "payload", "", "d", "(ILjava/lang/Object;)V", "f", "k", "", "Lcom/oplus/aiunit/vision/oqo;", "q", "()Ljava/util/Map;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "slotIndex", "holder", "j", "(Ljava/lang/Integer;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;)V", TypedValues.AttributesType.S_FRAME, CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Integer;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lcom/oplus/aiunit/vision/azm;)V", "g", "b", "(I)V", "selectedPage", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "setDeviceInfo", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "deviceInfo", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface p4n {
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

    @Nullable
    Proto.DeviceInfo getDeviceInfo();

    @NotNull
    TemplatePreviewFrame getItem(int position);

    boolean i();

    void j(@Nullable Integer slotIndex, @NotNull TemplatePreviewViewHolder holder);

    @NotNull
    Set<Integer> k();

    void l(@Nullable Integer slotIndex, @NotNull TemplatePreviewViewHolder holder, @NotNull TemplatePreviewFrame frame);

    boolean n(int position);

    @NotNull
    Map<Integer, VpRefreshPlan> q();
}
