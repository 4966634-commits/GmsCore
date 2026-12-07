package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.badlogic.gdx.graphics.Texture;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/uz0;", "", "Lcom/oplus/aiunit/vision/vo0;", "helper", "<init>", "(Lcom/oplus/aiunit/vision/vo0;)V", "Lcom/oplus/aiunit/vision/a4l;", "batch", "Lkotlin/Pair;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/a4l;)Lkotlin/Pair;", "", "c", "()V", "b", "Lcom/oplus/aiunit/vision/vo0;", "getHelper", "()Lcom/oplus/aiunit/vision/vo0;", "", "Lcom/badlogic/gdx/graphics/Texture;", "Ljava/util/List;", "textures", "", "I", "index", "d", "cnt", "e", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackgroundSprite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundSprite.kt\ncom/heytap/health/gdxui/stars/BackgroundSprite\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes10.dex */
public final class uz0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final vo0 helper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<Texture> textures;

    /* renamed from: c, reason: from kotlin metadata */
    public int index;

    /* renamed from: d, reason: from kotlin metadata */
    public int cnt;

    public uz0(@NotNull vo0 helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
        this.textures = new ArrayList();
        this.cnt = -1;
    }

    @NotNull
    public final Pair<Boolean, Boolean> a(@NotNull a4l batch) {
        a4l a4lVar;
        Intrinsics.checkNotNullParameter(batch, "batch");
        if (this.textures.size() < 120) {
            b();
        }
        c();
        Texture texture = (Texture) CollectionsKt.getOrNull(this.textures, this.index);
        if (texture != null) {
            a4lVar = batch;
            a4lVar.m(texture, 0.02f, 0.02f, 4.62f, 4.62f);
        } else {
            a4lVar = batch;
        }
        Texture texture2 = (Texture) this.helper.e("bg_cover.png");
        if (texture2 != null) {
            a4lVar.m(texture2, 0.02f, 0.02f, 4.62f, 4.62f);
        }
        return TuplesKt.to(Boolean.valueOf(texture2 != null), Boolean.valueOf(texture != null));
    }

    public final void b() {
        for (int size = this.textures.size(); size < 120; size++) {
            Texture texture = (Texture) this.helper.e(wo0.a.a(size));
            if (texture == null) {
                return;
            }
            this.textures.add(texture);
        }
    }

    public final void c() {
        if (this.textures.isEmpty()) {
            return;
        }
        int i = this.cnt + 1;
        this.cnt = i;
        if (i < 2) {
            return;
        }
        if (this.index < this.textures.size() - 1) {
            this.cnt = 0;
            this.index++;
        } else if (this.textures.size() == 120) {
            this.cnt = 0;
            this.index = 0;
        }
    }
}
