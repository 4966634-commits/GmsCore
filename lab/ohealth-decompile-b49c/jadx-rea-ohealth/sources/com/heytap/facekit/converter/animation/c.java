package com.heytap.facekit.converter.animation;

import androidx.camera.video.AudioStats;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.vuj;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u0000 K2\u00020\u0001:\u0007IKL5#%-B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u0012\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\u0012\u0010\"J/\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J/\u0010%\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010$J'\u0010&\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010'J/\u0010/\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100J/\u00102\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u00100J/\u00105\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020 2\u0006\u00107\u001a\u00020)2\u0006\u00108\u001a\u00020)H\u0002¢\u0006\u0004\b9\u0010:J7\u0010>\u001a\u00020 2\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020)2\u0006\u00107\u001a\u00020)2\u0006\u00108\u001a\u00020)2\u0006\u0010=\u001a\u00020\u0018H\u0002¢\u0006\u0004\b>\u0010?JW\u0010\u001f\u001a\u00020D2\u0006\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020)2\u0006\u0010B\u001a\u00020)2\u0006\u00107\u001a\u00020)2\u0006\u00108\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00182\u0006\u0010C\u001a\u00020 H\u0002¢\u0006\u0004\b\u001f\u0010EJ\u0017\u0010G\u001a\u00020D2\u0006\u0010F\u001a\u00020)H\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/heytap/facekit/converter/animation/c;", "", "Lcom/heytap/facekit/converter/animation/c$e;", Constants.EXTRA_PARAMS, "<init>", "(Lcom/heytap/facekit/converter/animation/c$e;)V", "Lcom/heytap/facekit/converter/animation/c$b;", "composite", "mask", "r", "(Lcom/heytap/facekit/converter/animation/c$b;Lcom/heytap/facekit/converter/animation/c$b;)Lcom/heytap/facekit/converter/animation/c$b;", "Lcom/heytap/facekit/converter/animation/c$d;", "t", "(Lcom/heytap/facekit/converter/animation/c$b;Lcom/heytap/facekit/converter/animation/c$b;)Lcom/heytap/facekit/converter/animation/c$d;", "", "w", "(Lcom/heytap/facekit/converter/animation/c$b;Lcom/heytap/facekit/converter/animation/c$b;)V", "Lcom/heytap/facekit/converter/animation/c$c;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/facekit/converter/animation/c$f;", "v", "(Lcom/heytap/facekit/converter/animation/c$c;)Lcom/heytap/facekit/converter/animation/c$f;", "u", "(Lcom/heytap/facekit/converter/animation/c$f;)Lcom/heytap/facekit/converter/animation/c$c;", "", "radius", "", "j", "(I)[I", "", "src", CmcdData.STREAMING_FORMAT_HLS, "", "dilate", "([BIIIZ)[B", "e", "([BIII)[B", "f", CmcdData.STREAM_TYPE_LIVE, "([BII)[B", "fgOpaque", "", "k", "([BII)D", "maskRgba", "g", "compositeRgba", "q", "([B[BII)[B", "person", TtmlNode.TAG_P, "bgRgba", "fgRgba", "d", "([B[BII)Lcom/heytap/facekit/converter/animation/c$c;", "diffMin", "identicalMax", "o", "(DD)Z", "fgOpaqueMin", "holeMax", "whiteSemiMax", "x", "(IDDDI)Z", "frameCount", "firstFrame", "bboxHoleMax", "pass", "", "(ILcom/heytap/facekit/converter/animation/c$c;IDDDDIZ)Ljava/lang/String;", "value", "n", "(D)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/facekit/converter/animation/c$e;", "b", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SplitParams params;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/facekit/converter/animation/c$b;", "", "", "name", "", "rgba", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "<init>", "(Ljava/lang/String;[BII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "[B", "c", "()[B", "I", "d", "()I", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final byte[] rgba;

        /* renamed from: c, reason: from kotlin metadata */
        public final int width;

        /* renamed from: d, reason: from kotlin metadata */
        public final int height;

        public b(@NotNull String name, @NotNull byte[] rgba, int i, int i2) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(rgba, "rgba");
            this.name = name;
            this.rgba = rgba;
            this.width = i;
            this.height = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final byte[] getRgba() {
            return this.rgba;
        }

        /* renamed from: d, reason: from getter */
        public final int getWidth() {
            return this.width;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR\"\u0010\u0019\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0005\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\f\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\nR\"\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b#\u0010\b\"\u0004\b$\u0010\nR\"\u0010'\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b&\u0010\u0018R\"\u0010)\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b(\u0010\u0018¨\u0006*"}, d2 = {"Lcom/heytap/facekit/converter/animation/c$c;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "()I", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", "fgOpaque", "b", "c", CmcdData.STREAM_TYPE_LIVE, "fgOnlyOpaque", "g", "q", "overlapOpaque", "", "D", "getFgTransPct", "()D", "n", "(D)V", "fgTransPct", "e", "j", "bboxInnerHolePct", "f", "k", "enclosedHolePct", CmcdData.STREAMING_FORMAT_HLS, "r", "semi", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_SS, "whiteSemi", TtmlNode.TAG_P, "overlapMeanDiff", "o", "overlapIdenticalPct", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.animation.c$c, reason: collision with other inner class name */
    public static final class C0314c {

        /* renamed from: a, reason: from kotlin metadata */
        public int fgOpaque;

        /* renamed from: b, reason: from kotlin metadata */
        public int fgOnlyOpaque;

        /* renamed from: c, reason: from kotlin metadata */
        public int overlapOpaque;

        /* renamed from: d, reason: from kotlin metadata */
        public double fgTransPct;

        /* renamed from: e, reason: from kotlin metadata */
        public double bboxInnerHolePct;

        /* renamed from: f, reason: from kotlin metadata */
        public double enclosedHolePct;

        /* renamed from: g, reason: from kotlin metadata */
        public int semi;

        /* renamed from: h, reason: from kotlin metadata */
        public int whiteSemi;

        /* renamed from: i, reason: from kotlin metadata */
        public double overlapMeanDiff;

        /* renamed from: j, reason: from kotlin metadata */
        public double overlapIdenticalPct;

        /* renamed from: a, reason: from getter */
        public final double getBboxInnerHolePct() {
            return this.bboxInnerHolePct;
        }

        /* renamed from: b, reason: from getter */
        public final double getEnclosedHolePct() {
            return this.enclosedHolePct;
        }

        /* renamed from: c, reason: from getter */
        public final int getFgOnlyOpaque() {
            return this.fgOnlyOpaque;
        }

        /* renamed from: d, reason: from getter */
        public final int getFgOpaque() {
            return this.fgOpaque;
        }

        /* renamed from: e, reason: from getter */
        public final double getOverlapIdenticalPct() {
            return this.overlapIdenticalPct;
        }

        /* renamed from: f, reason: from getter */
        public final double getOverlapMeanDiff() {
            return this.overlapMeanDiff;
        }

        /* renamed from: g, reason: from getter */
        public final int getOverlapOpaque() {
            return this.overlapOpaque;
        }

        /* renamed from: h, reason: from getter */
        public final int getSemi() {
            return this.semi;
        }

        /* renamed from: i, reason: from getter */
        public final int getWhiteSemi() {
            return this.whiteSemi;
        }

        public final void j(double d) {
            this.bboxInnerHolePct = d;
        }

        public final void k(double d) {
            this.enclosedHolePct = d;
        }

        public final void l(int i) {
            this.fgOnlyOpaque = i;
        }

        public final void m(int i) {
            this.fgOpaque = i;
        }

        public final void n(double d) {
            this.fgTransPct = d;
        }

        public final void o(double d) {
            this.overlapIdenticalPct = d;
        }

        public final void p(double d) {
            this.overlapMeanDiff = d;
        }

        public final void q(int i) {
            this.overlapOpaque = i;
        }

        public final void r(int i) {
            this.semi = i;
        }

        public final void s(int i) {
            this.whiteSemi = i;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/facekit/converter/animation/c$d;", "", "Lcom/heytap/facekit/converter/animation/c$b;", "bg", "fg", "Lcom/heytap/facekit/converter/animation/c$f;", "stats", "<init>", "(Lcom/heytap/facekit/converter/animation/c$b;Lcom/heytap/facekit/converter/animation/c$b;Lcom/heytap/facekit/converter/animation/c$f;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/facekit/converter/animation/c$b;", "()Lcom/heytap/facekit/converter/animation/c$b;", "b", "c", "Lcom/heytap/facekit/converter/animation/c$f;", "()Lcom/heytap/facekit/converter/animation/c$f;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final b bg;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final b fg;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final f stats;

        public d(@NotNull b bg, @NotNull b fg, @NotNull f stats) {
            Intrinsics.checkNotNullParameter(bg, "bg");
            Intrinsics.checkNotNullParameter(fg, "fg");
            Intrinsics.checkNotNullParameter(stats, "stats");
            this.bg = bg;
            this.fg = fg;
            this.stats = stats;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final b getBg() {
            return this.bg;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final b getFg() {
            return this.fg;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final f getStats() {
            return this.stats;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/heytap/facekit/converter/animation/c$e;", "", "", "maskThreshold", "closeRadius", "dilateRadius", "inpaintRadius", "inpaintDilate", "<init>", "(IIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "e", "b", "c", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.animation.c$e, reason: from toString */
    public static final /* data */ class SplitParams {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int maskThreshold;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int closeRadius;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int dilateRadius;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int inpaintRadius;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int inpaintDilate;

        public SplitParams() {
            this(0, 0, 0, 0, 0, 31, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getCloseRadius() {
            return this.closeRadius;
        }

        /* renamed from: b, reason: from getter */
        public final int getDilateRadius() {
            return this.dilateRadius;
        }

        /* renamed from: c, reason: from getter */
        public final int getInpaintDilate() {
            return this.inpaintDilate;
        }

        /* renamed from: d, reason: from getter */
        public final int getInpaintRadius() {
            return this.inpaintRadius;
        }

        /* renamed from: e, reason: from getter */
        public final int getMaskThreshold() {
            return this.maskThreshold;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SplitParams)) {
                return false;
            }
            SplitParams splitParams = (SplitParams) other;
            return this.maskThreshold == splitParams.maskThreshold && this.closeRadius == splitParams.closeRadius && this.dilateRadius == splitParams.dilateRadius && this.inpaintRadius == splitParams.inpaintRadius && this.inpaintDilate == splitParams.inpaintDilate;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.maskThreshold) * 31) + Integer.hashCode(this.closeRadius)) * 31) + Integer.hashCode(this.dilateRadius)) * 31) + Integer.hashCode(this.inpaintRadius)) * 31) + Integer.hashCode(this.inpaintDilate);
        }

        @NotNull
        public String toString() {
            return "SplitParams(maskThreshold=" + this.maskThreshold + ", closeRadius=" + this.closeRadius + ", dilateRadius=" + this.dilateRadius + ", inpaintRadius=" + this.inpaintRadius + ", inpaintDilate=" + this.inpaintDilate + ")";
        }

        public SplitParams(int i, int i2, int i3, int i4, int i5) {
            this.maskThreshold = i;
            this.closeRadius = i2;
            this.dilateRadius = i3;
            this.inpaintRadius = i4;
            this.inpaintDilate = i5;
        }

        public /* synthetic */ SplitParams(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 16 : i, (i6 & 2) != 0 ? 5 : i2, (i6 & 4) != 0 ? 1 : i3, (i6 & 8) != 0 ? 5 : i4, (i6 & 16) != 0 ? 1 : i5);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/heytap/facekit/converter/animation/c$f;", "", "", "fgOpaque", "", "enclosedHolePct", "bboxInnerHolePct", "overlapMeanDiff", "overlapIdenticalPct", "whiteSemi", "<init>", "(IDDDDI)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "()I", "b", "D", "()D", "d", "e", "f", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class f {

        /* renamed from: a, reason: from kotlin metadata */
        public final int fgOpaque;

        /* renamed from: b, reason: from kotlin metadata */
        public final double enclosedHolePct;

        /* renamed from: c, reason: from kotlin metadata */
        public final double bboxInnerHolePct;

        /* renamed from: d, reason: from kotlin metadata */
        public final double overlapMeanDiff;

        /* renamed from: e, reason: from kotlin metadata */
        public final double overlapIdenticalPct;

        /* renamed from: f, reason: from kotlin metadata */
        public final int whiteSemi;

        public f(int i, double d, double d2, double d3, double d4, int i2) {
            this.fgOpaque = i;
            this.enclosedHolePct = d;
            this.bboxInnerHolePct = d2;
            this.overlapMeanDiff = d3;
            this.overlapIdenticalPct = d4;
            this.whiteSemi = i2;
        }

        /* renamed from: a, reason: from getter */
        public final double getBboxInnerHolePct() {
            return this.bboxInnerHolePct;
        }

        /* renamed from: b, reason: from getter */
        public final double getEnclosedHolePct() {
            return this.enclosedHolePct;
        }

        /* renamed from: c, reason: from getter */
        public final int getFgOpaque() {
            return this.fgOpaque;
        }

        /* renamed from: d, reason: from getter */
        public final double getOverlapIdenticalPct() {
            return this.overlapIdenticalPct;
        }

        /* renamed from: e, reason: from getter */
        public final double getOverlapMeanDiff() {
            return this.overlapMeanDiff;
        }

        /* renamed from: f, reason: from getter */
        public final int getWhiteSemi() {
            return this.whiteSemi;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0016\u0010!\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0016\u0010#\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0012¨\u0006$"}, d2 = {"Lcom/heytap/facekit/converter/animation/c$g;", "", "<init>", "(Lcom/heytap/facekit/converter/animation/c;)V", "Lcom/heytap/facekit/converter/animation/c$f;", CmcdData.STREAMING_FORMAT_SS, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/facekit/converter/animation/c$f;)V", "", "c", "()Z", "", "b", "()Ljava/lang/String;", "Z", "hasFrame", "", "I", "frameCount", "Lcom/heytap/facekit/converter/animation/c$f;", "firstFrame", "d", "fgOpaqueMin", "", "e", "D", "holeMax", "f", "bboxHoleMax", "g", "diffMin", CmcdData.STREAMING_FORMAT_HLS, "identicalMax", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "whiteSemiMax", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class g {

        /* renamed from: a, reason: from kotlin metadata */
        public boolean hasFrame;

        /* renamed from: b, reason: from kotlin metadata */
        public int frameCount;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public f firstFrame;

        /* renamed from: d, reason: from kotlin metadata */
        public int fgOpaqueMin;

        /* renamed from: e, reason: from kotlin metadata */
        public double holeMax;

        /* renamed from: f, reason: from kotlin metadata */
        public double bboxHoleMax;

        /* renamed from: g, reason: from kotlin metadata */
        public double diffMin;

        /* renamed from: h, reason: from kotlin metadata */
        public double identicalMax;

        /* renamed from: i, reason: from kotlin metadata */
        public int whiteSemiMax;

        public g() {
        }

        public final void a(@NotNull f s) {
            Intrinsics.checkNotNullParameter(s, "s");
            this.frameCount++;
            if (this.hasFrame) {
                this.fgOpaqueMin = Math.min(this.fgOpaqueMin, s.getFgOpaque());
                this.holeMax = Math.max(this.holeMax, s.getEnclosedHolePct());
                this.bboxHoleMax = Math.max(this.bboxHoleMax, s.getBboxInnerHolePct());
                this.diffMin = Math.min(this.diffMin, s.getOverlapMeanDiff());
                this.identicalMax = Math.max(this.identicalMax, s.getOverlapIdenticalPct());
                this.whiteSemiMax = Math.max(this.whiteSemiMax, s.getWhiteSemi());
                return;
            }
            this.hasFrame = true;
            this.firstFrame = s;
            this.fgOpaqueMin = s.getFgOpaque();
            this.holeMax = s.getEnclosedHolePct();
            this.bboxHoleMax = s.getBboxInnerHolePct();
            this.diffMin = s.getOverlapMeanDiff();
            this.identicalMax = s.getOverlapIdenticalPct();
            this.whiteSemiMax = s.getWhiteSemi();
        }

        @NotNull
        public final String b() {
            f fVar = this.firstFrame;
            if (fVar == null) {
                return "frames=0\nVALIDATION: PASS";
            }
            c cVar = c.this;
            return cVar.h(this.frameCount, cVar.u(fVar), this.fgOpaqueMin, this.holeMax, this.bboxHoleMax, this.diffMin, this.identicalMax, this.whiteSemiMax, c());
        }

        public final boolean c() {
            if (this.hasFrame) {
                return c.this.x(this.fgOpaqueMin, this.holeMax, this.diffMin, this.identicalMax, this.whiteSemiMax);
            }
            return true;
        }
    }

    public c(@NotNull SplitParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }

    public static final String i(boolean z) {
        return z ? "[pass]" : "[FAIL]";
    }

    public static final void m(int i, int i2, byte[] bArr, byte[] bArr2, ArrayList<Integer> arrayList, int i3, int i4) {
        if (i3 < 0 || i4 < 0 || i3 >= i || i4 >= i2) {
            return;
        }
        int i5 = (i4 * i) + i3;
        if (bArr[i5] == 0 && bArr2[i5] == 0) {
            bArr[i5] = 1;
            arrayList.add(Integer.valueOf(i5));
        }
    }

    public final C0314c d(byte[] bgRgba, byte[] fgRgba, int w, int h) {
        int i;
        int i2;
        int i3;
        int i4;
        C0314c c0314c = new C0314c();
        int i5 = w * h;
        byte[] bArr = new byte[i5];
        byte[] bArr2 = new byte[i5];
        int i6 = -1;
        int i7 = w;
        int i8 = h;
        double d2 = 0.0d;
        int i9 = 0;
        int i10 = 0;
        int i11 = -1;
        for (int i12 = 0; i12 < h; i12++) {
            int i13 = i12 * w;
            int i14 = i13 * 4;
            int i15 = 0;
            while (i15 < w) {
                int i16 = i14 + (i15 * 4);
                int i17 = i16 + 3;
                byte[] bArr3 = bArr2;
                int i18 = fgRgba[i17] & 255;
                double d3 = d2;
                int i19 = bgRgba[i17] & 255;
                int i20 = i13 + i15;
                boolean z = i18 > 245;
                boolean z2 = i18 < 10;
                boolean z3 = i19 > 245;
                if (z) {
                    c0314c.m(c0314c.getFgOpaque() + 1);
                    bArr[i20] = 1;
                    if (i15 < i7) {
                        i7 = i15;
                    }
                    if (i15 > i6) {
                        i6 = i15;
                    }
                    if (i12 < i8) {
                        i8 = i12;
                    }
                    if (i12 > i11) {
                        i11 = i12;
                    }
                }
                if (z2) {
                    bArr3[i20] = 1;
                }
                if (z && !z3) {
                    c0314c.l(c0314c.getFgOnlyOpaque() + 1);
                }
                if (z && z3) {
                    c0314c.q(c0314c.getOverlapOpaque() + 1);
                    i9++;
                    int iAbs = Math.abs((fgRgba[i16] & 255) - (bgRgba[i16] & 255));
                    int i21 = i16 + 1;
                    i3 = i6;
                    int iAbs2 = Math.abs((fgRgba[i21] & 255) - (bgRgba[i21] & 255));
                    int i22 = i16 + 2;
                    int iAbs3 = iAbs + iAbs2 + Math.abs((fgRgba[i22] & 255) - (bgRgba[i22] & 255));
                    i4 = i11;
                    d3 += iAbs3;
                    if (iAbs3 < 15) {
                        i10++;
                    }
                } else {
                    i3 = i6;
                    i4 = i11;
                }
                if (10 <= i18 && i18 < 246) {
                    c0314c.r(c0314c.getSemi() + 1);
                    if ((fgRgba[i16] & 255) > 240 && (fgRgba[i16 + 1] & 255) > 240 && (fgRgba[i16 + 2] & 255) > 240) {
                        c0314c.s(c0314c.getWhiteSemi() + 1);
                    }
                }
                i15++;
                i11 = i4;
                i6 = i3;
                bArr2 = bArr3;
                d2 = d3;
            }
        }
        byte[] bArr4 = bArr2;
        int i23 = 0;
        for (int i24 = 0; i24 < i5; i24++) {
            if (bArr4[i24] != 0) {
                i23++;
            }
        }
        c0314c.n((i23 * 100.0d) / Math.max(i5, 1));
        c0314c.k(k(bArr, w, h));
        if (i6 >= i7 && i11 >= i8) {
            if (i8 <= i11) {
                i2 = 0;
                int i25 = 0;
                while (true) {
                    if (i7 <= i6) {
                        int i26 = i7;
                        while (true) {
                            i25++;
                            if (bArr4[(i8 * w) + i26] != 0) {
                                i2++;
                            }
                            if (i26 == i6) {
                                break;
                            }
                            i26++;
                        }
                    }
                    if (i8 == i11) {
                        break;
                    }
                    i8++;
                }
                i = i25;
            } else {
                i = 0;
                i2 = 0;
            }
            c0314c.j((i2 * 100.0d) / Math.max(i, 1));
        }
        if (i9 > 0) {
            double d4 = i9;
            c0314c.p(d2 / d4);
            c0314c.o((i10 * 100.0d) / d4);
        }
        return c0314c;
    }

    public final byte[] e(byte[] src, int w, int h, int radius) {
        return radius <= 0 ? src : s(s(src, w, h, radius, true), w, h, radius, false);
    }

    public final byte[] f(byte[] src, int w, int h, int radius) {
        return radius <= 0 ? src : s(src, w, h, radius, true);
    }

    public final byte[] g(byte[] maskRgba, int w, int h) {
        byte[] bArr = new byte[w * h];
        for (int i = 0; i < h; i++) {
            int i2 = i * w;
            int i3 = i2 * 4;
            for (int i4 = 0; i4 < w; i4++) {
                if ((maskRgba[(i4 * 4) + i3 + 3] & 255) >= this.params.getMaskThreshold()) {
                    bArr[i2 + i4] = 1;
                }
            }
        }
        byte[] bArrL = l(e(bArr, w, h, this.params.getCloseRadius()), w, h);
        return this.params.getDilateRadius() > 0 ? f(bArrL, w, h, this.params.getDilateRadius()) : bArrL;
    }

    public final String h(int frameCount, C0314c firstFrame, int fgOpaqueMin, double holeMax, double bboxHoleMax, double diffMin, double identicalMax, int whiteSemiMax, boolean pass) {
        StringBuilder sb = new StringBuilder();
        sb.append("frames=" + frameCount + "\n");
        sb.append("fg_opaque min=" + fgOpaqueMin + " (expect >10000) " + i(fgOpaqueMin > 10000) + "\n");
        String strN = n(holeMax);
        sb.append("enclosed_hole_pct max=" + strN + "% (expect <1%) " + i(holeMax < 1.0d) + "\n");
        String strN2 = n(bboxHoleMax);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("bbox_inner_hole_pct max=");
        sb2.append(strN2);
        sb2.append("% (concave silhouette, informational only)\n");
        sb.append(sb2.toString());
        String strN3 = n(diffMin);
        sb.append("overlap_mean_diff min=" + strN3 + " (expect >20) " + i(diffMin > 20.0d) + "\n");
        sb.append("overlap_identical_pct max=" + n(identicalMax) + "% (expect <5%, or <12% when mean_diff>80) " + i(o(diffMin, identicalMax)) + "\n");
        sb.append("white_semi max=" + whiteSemiMax + " (expect 0) " + i(whiteSemiMax == 0) + "\n");
        sb.append(pass ? "VALIDATION: PASS" : "VALIDATION: FAIL");
        sb.append("\nsample first frame: fg_opaque=" + firstFrame.getFgOpaque() + " overlap_mean_diff=" + n(firstFrame.getOverlapMeanDiff()) + " overlap_identical_pct=" + n(firstFrame.getOverlapIdenticalPct()) + "%");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final int[] j(int radius) {
        if (radius <= 0) {
            return new int[]{0, 0};
        }
        int i = radius * radius;
        ArrayList arrayList = new ArrayList();
        int i2 = -radius;
        if (i2 <= radius) {
            int i3 = i2;
            while (true) {
                if (i2 <= radius) {
                    int i4 = i2;
                    while (true) {
                        if ((i4 * i4) + (i3 * i3) <= i) {
                            arrayList.add(Integer.valueOf(i4));
                            arrayList.add(Integer.valueOf(i3));
                        }
                        if (i4 == radius) {
                            break;
                        }
                        i4++;
                    }
                }
                if (i3 == radius) {
                    break;
                }
                i3++;
            }
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public final double k(byte[] fgOpaque, int w, int h) {
        int i = 0;
        for (byte b2 : fgOpaque) {
            if (b2 != 0) {
                i++;
            }
        }
        if (i == 0) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        byte[] bArrL = l(fgOpaque, w, h);
        int length = bArrL.length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (bArrL[i4] != 0) {
                i2++;
                if (fgOpaque[i4] == 0) {
                    i3++;
                }
            }
        }
        return i2 == 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : (i3 * 100.0d) / i2;
    }

    public final byte[] l(byte[] src, int w, int h) {
        int i = w * h;
        byte[] bArr = new byte[i];
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < w; i2++) {
            m(w, h, bArr, src, arrayList, i2, 0);
            m(w, h, bArr, src, arrayList, i2, h - 1);
        }
        for (int i3 = 0; i3 < h; i3++) {
            m(w, h, bArr, src, arrayList, 0, i3);
            m(w, h, bArr, src, arrayList, w - 1, i3);
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            Object obj = arrayList.get(i4);
            Intrinsics.checkNotNullExpressionValue(obj, "queue[qi]");
            int iIntValue = ((Number) obj).intValue();
            i4++;
            int i5 = iIntValue % w;
            int i6 = iIntValue / w;
            m(w, h, bArr, src, arrayList, i5 - 1, i6);
            m(w, h, bArr, src, arrayList, i5 + 1, i6);
            m(w, h, bArr, src, arrayList, i5, i6 - 1);
            m(w, h, bArr, src, arrayList, i5, i6 + 1);
        }
        byte[] bArrCopyOf = Arrays.copyOf(src, src.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        for (int i7 = 0; i7 < i; i7++) {
            if (bArr[i7] == 0 && src[i7] == 0) {
                bArrCopyOf[i7] = 1;
            }
        }
        return bArrCopyOf;
    }

    public final String n(double value) {
        long jRoundToLong = MathKt.roundToLong(value * 100.0d);
        long j = 100;
        return (jRoundToLong / j) + "." + StringsKt.padStart(String.valueOf((int) (jRoundToLong % j)), 2, '0');
    }

    public final boolean o(double diffMin, double identicalMax) {
        if (identicalMax < 5.0d) {
            return true;
        }
        return diffMin > 80.0d && identicalMax < 12.0d;
    }

    public final byte[] p(byte[] compositeRgba, byte[] person, int w, int h) {
        int i = w * h;
        byte[] bArr = new byte[i * 3];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 3;
            int i4 = i2 * 4;
            bArr[i3] = compositeRgba[i4];
            bArr[i3 + 1] = compositeRgba[i4 + 1];
            bArr[i3 + 2] = compositeRgba[i4 + 2];
        }
        if (this.params.getInpaintDilate() > 0) {
            person = f(person, w, h, this.params.getInpaintDilate());
        }
        vuj.a.d(bArr, person, w, h, this.params.getInpaintRadius());
        byte[] bArr2 = new byte[i * 4];
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = i5 * 4;
            int i7 = i5 * 3;
            bArr2[i6] = bArr[i7];
            bArr2[i6 + 1] = bArr[i7 + 1];
            bArr2[i6 + 2] = bArr[i7 + 2];
            bArr2[i6 + 3] = -1;
        }
        return bArr2;
    }

    public final byte[] q(byte[] compositeRgba, byte[] maskRgba, int w, int h) {
        byte[] bArr = new byte[w * h * 4];
        for (int i = 0; i < h; i++) {
            int i2 = i * w * 4;
            for (int i3 = 0; i3 < w; i3++) {
                int i4 = (i3 * 4) + i2;
                int i5 = i4 + 3;
                int i6 = maskRgba[i5] & 255;
                if (i6 < this.params.getMaskThreshold()) {
                    bArr[i4] = 0;
                    bArr[i4 + 1] = 0;
                    bArr[i4 + 2] = 0;
                    bArr[i5] = 0;
                } else {
                    bArr[i4] = compositeRgba[i4];
                    int i7 = i4 + 1;
                    bArr[i7] = compositeRgba[i7];
                    int i8 = i4 + 2;
                    bArr[i8] = compositeRgba[i8];
                    bArr[i5] = (byte) i6;
                }
            }
        }
        return bArr;
    }

    @NotNull
    public final b r(@NotNull b composite, @NotNull b mask) {
        Intrinsics.checkNotNullParameter(composite, "composite");
        Intrinsics.checkNotNullParameter(mask, "mask");
        w(composite, mask);
        int width = composite.getWidth();
        int height = composite.getHeight();
        return new b(composite.getName(), q(composite.getRgba(), mask.getRgba(), width, height), width, height);
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    public final byte[] s(byte[] src, int w, int h, int radius, boolean dilate) {
        byte[] bArr = new byte[w * h];
        int[] iArrJ = j(radius);
        for (int i = 0; i < h; i++) {
            for (int i2 = 0; i2 < w; i2++) {
                byte b2 = !dilate;
                int i3 = 0;
                while (true) {
                    if (i3 < iArrJ.length) {
                        int i4 = iArrJ[i3] + i2;
                        int i5 = iArrJ[i3 + 1] + i;
                        i3 += 2;
                        if (i4 < 0 || i5 < 0 || i4 >= w || i5 >= h) {
                            if (!dilate) {
                                break;
                            }
                        } else {
                            byte b3 = src[(i5 * w) + i4];
                            if (!dilate) {
                                if (b3 == 0) {
                                    break;
                                }
                            } else {
                                if (b3 != 0) {
                                    b2 = 1;
                                    break;
                                }
                            }
                        }
                    }
                }
                b2 = 0;
                bArr[(i * w) + i2] = b2;
            }
        }
        return bArr;
    }

    @NotNull
    public final d t(@NotNull b composite, @NotNull b mask) {
        Intrinsics.checkNotNullParameter(composite, "composite");
        Intrinsics.checkNotNullParameter(mask, "mask");
        w(composite, mask);
        int width = composite.getWidth();
        int height = composite.getHeight();
        byte[] bArrG = g(mask.getRgba(), width, height);
        byte[] bArrQ = q(composite.getRgba(), mask.getRgba(), width, height);
        byte[] bArrP = p(composite.getRgba(), bArrG, width, height);
        return new d(new b(composite.getName(), bArrP, width, height), new b(composite.getName(), bArrQ, width, height), v(d(bArrP, bArrQ, width, height)));
    }

    public final C0314c u(f s) {
        C0314c c0314c = new C0314c();
        c0314c.m(s.getFgOpaque());
        c0314c.k(s.getEnclosedHolePct());
        c0314c.j(s.getBboxInnerHolePct());
        c0314c.p(s.getOverlapMeanDiff());
        c0314c.o(s.getOverlapIdenticalPct());
        c0314c.s(s.getWhiteSemi());
        return c0314c;
    }

    public final f v(C0314c s) {
        return new f(s.getFgOpaque(), s.getEnclosedHolePct(), s.getBboxInnerHolePct(), s.getOverlapMeanDiff(), s.getOverlapIdenticalPct(), s.getWhiteSemi());
    }

    public final void w(b composite, b mask) {
        if (composite.getWidth() != mask.getWidth() || composite.getHeight() != mask.getHeight()) {
            throw new IllegalArgumentException("尺寸不一致: " + composite.getName() + "(" + composite.getWidth() + "x" + composite.getHeight() + ") vs " + mask.getName() + "(" + mask.getWidth() + "x" + mask.getHeight() + ")");
        }
        int width = composite.getWidth();
        int height = composite.getHeight();
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("帧尺寸非法: " + composite.getName() + "(" + width + "x" + height + ")");
        }
        int i = width * height * 4;
        if (composite.getRgba().length < i || mask.getRgba().length < i) {
            throw new IllegalArgumentException("帧像素长度异常: " + composite.getName() + zzfjs.zzaO + composite.getRgba().length + " / " + mask.getName() + zzfjs.zzaO + mask.getRgba().length + "，期望 ≥ " + i);
        }
    }

    public final boolean x(int fgOpaqueMin, double holeMax, double diffMin, double identicalMax, int whiteSemiMax) {
        return fgOpaqueMin > 10000 && holeMax < 1.0d && diffMin > 20.0d && whiteSemiMax == 0 && o(diffMin, identicalMax);
    }

    public /* synthetic */ c(SplitParams splitParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            splitParams = new SplitParams(0, 0, 0, 0, 0, 31, null);
        }
        this(splitParams);
    }
}
