package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventBlackEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\tJ\u000f\u0010\u0013\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\tJ\u001b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u0014H&¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0015H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\nH&¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\n0#0\"H&¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\n\u0018\u00010#H&¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010\u0010J\u000f\u0010)\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010\u0010J\u000f\u0010*\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010\u0010J\u001f\u0010.\u001a\u00020-2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u0015H&¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H&¢\u0006\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/nv9;", "", "", "isTest", "", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "", "f", "()J", "", "q", "()I", "c", CmcdData.STREAMING_FORMAT_SS, TtmlNode.TAG_P, "()Z", "b", CmcdData.STREAM_TYPE_LIVE, "g", "", "", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventBlackEntity;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/Map;", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "j", "()Ljava/lang/String;", "d", "productId", "version", "u", "(Ljava/lang/String;I)V", "", "Lkotlin/Pair;", "k", "()Ljava/util/List;", "t", "()Lkotlin/Pair;", CmcdData.OBJECT_TYPE_MANIFEST, "n", "r", "eventGroup", "eventId", "Lcom/oplus/aiunit/vision/wl1;", "o", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/wl1;", "Lcom/oplus/aiunit/vision/vvg;", "callback", "e", "(Lcom/oplus/aiunit/vision/vvg;)V", "release", "()V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public interface nv9 {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class a {
        public static /* synthetic */ void a(nv9 nv9Var, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
            }
            if ((i & 1) != 0) {
                z = pf8.m.d();
            }
            nv9Var.h(z);
        }
    }

    @NotNull
    Map<String, EventRuleEntity> a();

    boolean b();

    long c();

    @NotNull
    String d();

    void e(@NotNull vvg callback);

    long f();

    long g();

    void h(boolean isTest);

    @NotNull
    Map<String, EventBlackEntity> i();

    @NotNull
    String j();

    @NotNull
    List<Pair<String, Integer>> k();

    long l();

    boolean m();

    boolean n();

    @NotNull
    wl1 o(@NotNull String eventGroup, @NotNull String eventId);

    boolean p();

    int q();

    boolean r();

    void release();

    int s();

    @Nullable
    Pair<String, Integer> t();

    void u(@NotNull String productId, int version);
}
