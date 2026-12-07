package com.heytap.facekit.converter.animation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.converter.animation.c;
import com.heytap.facekit.converter.animation.c.g;
import com.heytap.facekit.converter.image.ImageFormat;
import com.heytap.facekit.platform.Lz4Compressor;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.alb;
import com.oplus.aiunit.vision.f3a;
import com.oplus.aiunit.vision.ujb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0000\u0018\u0000 U2\u00020\u0001:\u0007C@05\u001dD\u0018B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001d\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b*\u0010+J\u001f\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u00101J%\u00102\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b2\u00103J'\u00105\u001a\u00020/2\u0006\u00104\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u00106J/\u00109\u001a\u00020\u00162\u0006\u00107\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u0016H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0011H\u0002¢\u0006\u0004\b>\u0010?J'\u0010A\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u0011H\u0002¢\u0006\u0004\bA\u0010BJ/\u0010D\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00162\u0006\u0010F\u001a\u00020\u0016H\u0002¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020/2\u0006\u0010I\u001a\u00020\b¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020/2\u0006\u0010I\u001a\u00020\b¢\u0006\u0004\bL\u0010KJ\u0015\u0010N\u001a\u00020/2\u0006\u0010M\u001a\u00020\u0011¢\u0006\u0004\bN\u0010OJ'\u0010Q\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u001b¢\u0006\u0004\bQ\u0010RJE\u0010T\u001a\u0004\u0018\u00010\b2\u0018\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001b0\u000b2\u001a\b\u0002\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001b0\u000b¢\u0006\u0004\bT\u0010\u0010JE\u0010U\u001a\u0004\u0018\u00010\b2\u0018\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001b0\u000b2\u001a\b\u0002\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001b0\u000b¢\u0006\u0004\bU\u0010\u0010J\r\u0010V\u001a\u00020\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010Y\u001a\u00020X¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\b¢\u0006\u0004\b[\u0010\\R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010]R\u0016\u0010_\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010^R\u0016\u0010`\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010^R\u0016\u0010M\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010aR\u0016\u0010b\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010aR\u0016\u0010c\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010aR\u0016\u0010e\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010dR\u0016\u0010f\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010aR\u0016\u0010h\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010gR\u0016\u0010i\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010^¨\u0006j"}, d2 = {"Lcom/heytap/facekit/converter/animation/a;", "", "Lcom/oplus/aiunit/vision/f3a;", "imagePixelDecoder", "<init>", "(Lcom/oplus/aiunit/vision/f3a;)V", "Lcom/heytap/facekit/converter/animation/a$d;", "provider", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/facekit/converter/animation/a$d;)Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/ujb;", "bgFrames", "fgFrames", "r", "(Ljava/util/List;Ljava/util/List;)Ljava/lang/String;", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Lcom/heytap/facekit/converter/animation/a$f;", "rect", "", "payloads", "g", "(IILcom/heytap/facekit/converter/animation/a$f;Ljava/util/List;)Ljava/lang/String;", "", "Lkotlin/Pair;", "staticPair", "e", "(Ljava/util/List;Ljava/util/List;Lkotlin/Pair;)Ljava/lang/String;", "Lcom/heytap/facekit/converter/animation/a$e;", "u", "()Lcom/heytap/facekit/converter/animation/a$e;", "Lcom/heytap/facekit/converter/animation/c$b;", TypedValues.AttributesType.S_FRAME, "z", "(Lcom/heytap/facekit/converter/animation/c$b;)Lcom/oplus/aiunit/vision/ujb;", "folder", "Lcom/heytap/facekit/converter/animation/AnimationFrameLister$a;", "t", "(Ljava/lang/String;)Lcom/heytap/facekit/converter/animation/AnimationFrameLister$a;", TtmlNode.TAG_P, "(Ljava/util/List;)Lcom/heytap/facekit/converter/animation/a$f;", "Lcom/heytap/facekit/converter/animation/a$g;", "acc", "fg", "", "c", "(Lcom/heytap/facekit/converter/animation/a$g;Lcom/oplus/aiunit/vision/ujb;)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Lcom/heytap/facekit/converter/animation/a$f;)[B", "mask", "d", "([BLcom/oplus/aiunit/vision/ujb;Lcom/heytap/facekit/converter/animation/a$f;)V", "bg", "staticOpaqueMask", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ujb;Lcom/oplus/aiunit/vision/ujb;Lcom/heytap/facekit/converter/animation/a$f;[B)[B", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/ujb;Lcom/heytap/facekit/converter/animation/a$f;)[B", "alpha", "n", "(I)I", "b", "v", "(III)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "f", "(IIII)I", ResourcesUtil.ResourceType.RAW, "o", "([B)[B", "path", "w", "(Ljava/lang/String;)V", "x", "fps", "y", "(I)V", "segmentStaticAbs", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/Pair;)Ljava/lang/String;", "states", "j", "k", "q", "()[B", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "B", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/f3a;", "Ljava/lang/String;", "bgFolder", "fgFolder", "I", "transparentThreshold", "opaqueThreshold", "[B", "payload", "totalFrameCount", "Z", "validatePass", "validateReport", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final byte[] l = {65, 78, 70, 49};

    @NotNull
    public static final List<String> m = AnimationFrameLister.a.b();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final f3a imagePixelDecoder;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String bgFolder;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String fgFolder;

    /* renamed from: d, reason: from kotlin metadata */
    public int fps;

    /* renamed from: e, reason: from kotlin metadata */
    public int transparentThreshold;

    /* renamed from: f, reason: from kotlin metadata */
    public int opaqueThreshold;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public byte[] payload;

    /* renamed from: h, reason: from kotlin metadata */
    public int totalFrameCount;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean validatePass;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String validateReport;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B5\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\t\u001a\u00060\bR\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J%\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0012R&\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0018\u0010\t\u001a\u00060\bR\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/facekit/converter/animation/a$a;", "Lcom/heytap/facekit/converter/animation/a$d;", "", "Lkotlin/Pair;", "", "framePairs", "Lcom/heytap/facekit/converter/animation/c;", "splitter", "Lcom/heytap/facekit/converter/animation/c$g;", "validateAcc", "<init>", "(Lcom/heytap/facekit/converter/animation/a;Ljava/util/List;Lcom/heytap/facekit/converter/animation/c;Lcom/heytap/facekit/converter/animation/c$g;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/ujb;", "b", "(I)Lcom/oplus/aiunit/vision/ujb;", "e", "(I)Lkotlin/Pair;", "c", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "Lcom/heytap/facekit/converter/animation/c$b;", "f", "Ljava/util/List;", "Lcom/heytap/facekit/converter/animation/c;", "Lcom/heytap/facekit/converter/animation/c$g;", "getSize", "()I", "size", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.animation.a$a, reason: collision with other inner class name */
    public final class C0312a implements d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<String, String>> framePairs;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final com.heytap.facekit.converter.animation.c splitter;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final c.g validateAcc;
        public final /* synthetic */ a d;

        public C0312a(@NotNull a aVar, @NotNull List<Pair<String, String>> framePairs, @NotNull com.heytap.facekit.converter.animation.c splitter, c.g validateAcc) {
            Intrinsics.checkNotNullParameter(framePairs, "framePairs");
            Intrinsics.checkNotNullParameter(splitter, "splitter");
            Intrinsics.checkNotNullParameter(validateAcc, "validateAcc");
            this.d = aVar;
            this.framePairs = framePairs;
            this.splitter = splitter;
            this.validateAcc = validateAcc;
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @NotNull
        public String a(int i) {
            return c(i);
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @Nullable
        public ujb b(int i) {
            Pair<c.b, c.b> pairF = f(i);
            if (pairF == null) {
                return null;
            }
            return this.d.z(this.splitter.r(pairF.component1(), pairF.component2()));
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @NotNull
        public String c(int i) {
            Pair<String, String> pair = this.framePairs.get(i);
            return "图片读取失败: " + pair.component1() + " / " + pair.component2();
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @NotNull
        public String d(int i) {
            Pair<String, String> pair = this.framePairs.get(i);
            return "存在非统一尺寸帧: " + pair.component1() + " / " + pair.component2();
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @Nullable
        public Pair<ujb, ujb> e(int i) {
            Pair<c.b, c.b> pairF = f(i);
            if (pairF == null) {
                return null;
            }
            c.d dVarT = this.splitter.t(pairF.component1(), pairF.component2());
            this.validateAcc.a(dVarT.getStats());
            return TuplesKt.to(this.d.z(dVarT.getBg()), this.d.z(dVarT.getFg()));
        }

        public final Pair<c.b, c.b> f(int i) {
            ujb ujbVarB;
            Pair<String, String> pair = this.framePairs.get(i);
            String strComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            ujb ujbVarB2 = this.d.imagePixelDecoder.b(strComponent1);
            if (ujbVarB2 == null || (ujbVarB = this.d.imagePixelDecoder.b(strComponent2)) == null) {
                return null;
            }
            return TuplesKt.to(new c.b(StringsKt.substringAfterLast$default(strComponent1, '/', (String) null, 2, (Object) null), ujbVarB2.getPixelData(), ujbVarB2.getWidth(), ujbVarB2.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String()), new c.b(StringsKt.substringAfterLast$default(strComponent2, '/', (String) null, 2, (Object) null), ujbVarB.getPixelData(), ujbVarB.getWidth(), ujbVarB.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String()));
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        public int getSize() {
            return this.framePairs.size();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R&\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/facekit/converter/animation/a$c;", "Lcom/heytap/facekit/converter/animation/a$d;", "", "Lkotlin/Pair;", "", "framePairs", "<init>", "(Lcom/heytap/facekit/converter/animation/a;Ljava/util/List;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/ujb;", "b", "(I)Lcom/oplus/aiunit/vision/ujb;", "e", "(I)Lkotlin/Pair;", "c", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "Ljava/util/List;", "getSize", "()I", "size", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class c implements d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<String, String>> framePairs;
        public final /* synthetic */ a b;

        public c(@NotNull a aVar, List<Pair<String, String>> framePairs) {
            Intrinsics.checkNotNullParameter(framePairs, "framePairs");
            this.b = aVar;
            this.framePairs = framePairs;
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @NotNull
        public String a(int i) {
            return c(i);
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @Nullable
        public ujb b(int i) {
            return this.b.imagePixelDecoder.a(this.framePairs.get(i).getSecond());
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @NotNull
        public String c(int i) {
            Pair<String, String> pair = this.framePairs.get(i);
            return "图片读取失败: " + pair.component1() + " / " + pair.component2();
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @NotNull
        public String d(int i) {
            Pair<String, String> pair = this.framePairs.get(i);
            return "存在非统一尺寸帧: " + pair.component1() + " / " + pair.component2();
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        @Nullable
        public Pair<ujb, ujb> e(int i) {
            ujb ujbVarA;
            Pair<String, String> pair = this.framePairs.get(i);
            String strComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            ujb ujbVarA2 = this.b.imagePixelDecoder.a(strComponent1);
            if (ujbVarA2 == null || (ujbVarA = this.b.imagePixelDecoder.a(strComponent2)) == null) {
                return null;
            }
            return TuplesKt.to(ujbVarA2, ujbVarA);
        }

        @Override // com.heytap.facekit.converter.animation.a.d
        public int getSize() {
            return this.framePairs.size();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bb\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/facekit/converter/animation/a$d;", "", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/ujb;", "b", "(I)Lcom/oplus/aiunit/vision/ujb;", "Lkotlin/Pair;", "e", "(I)Lkotlin/Pair;", "", "c", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "getSize", "()I", "size", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface d {
        @NotNull
        String a(int i);

        @Nullable
        ujb b(int i);

        @NotNull
        String c(int i);

        @NotNull
        String d(int i);

        @Nullable
        Pair<ujb, ujb> e(int i);

        int getSize();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\nB-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\r\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/facekit/converter/animation/a$e;", "", "", "Lcom/oplus/aiunit/vision/ujb;", "bgFrames", "fgFrames", "", "errorMessage", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<ujb> bgFrames;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<ujb> fgFrames;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final String errorMessage;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/facekit/converter/animation/a$e$a;", "", "<init>", "()V", "", "message", "Lcom/heytap/facekit/converter/animation/a$e;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/facekit/converter/animation/a$e;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.heytap.facekit.converter.animation.a$e$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final e a(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new e(CollectionsKt.emptyList(), CollectionsKt.emptyList(), message);
            }

            public Companion() {
            }
        }

        public e(@NotNull List<ujb> bgFrames, @NotNull List<ujb> fgFrames, @Nullable String str) {
            Intrinsics.checkNotNullParameter(bgFrames, "bgFrames");
            Intrinsics.checkNotNullParameter(fgFrames, "fgFrames");
            this.bgFrames = bgFrames;
            this.fgFrames = fgFrames;
            this.errorMessage = str;
        }

        @NotNull
        public final List<ujb> a() {
            return this.bgFrames;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final List<ujb> c() {
            return this.fgFrames;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/facekit/converter/animation/a$f;", "", "", "x", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "", "valid", "<init>", "(IIIIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "e", "c", "Z", "()Z", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.animation.a$f, reason: from toString */
    public static final /* data */ class Rect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean valid;

        public Rect(int i, int i2, int i3, int i4, boolean z) {
            this.x = i;
            this.y = i2;
            this.w = i3;
            this.h = i4;
            this.valid = z;
        }

        /* renamed from: a, reason: from getter */
        public final int getH() {
            return this.h;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getValid() {
            return this.valid;
        }

        /* renamed from: c, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* renamed from: d, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: e, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rect)) {
                return false;
            }
            Rect rect = (Rect) other;
            return this.x == rect.x && this.y == rect.y && this.w == rect.w && this.h == rect.h && this.valid == rect.valid;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
            boolean z = this.valid;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return iHashCode + i;
        }

        @NotNull
        public String toString() {
            return "Rect(x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", valid=" + this.valid + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b\"\u0004\b\u0013\u0010\rR\"\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0015\u0010\rR\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/facekit/converter/animation/a$g;", "", "<init>", "()V", "Lcom/heytap/facekit/converter/animation/a$f;", "k", "()Lcom/heytap/facekit/converter/animation/a$f;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "minX", "b", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "minY", "f", "maxX", "g", "maxY", "", "e", "Z", "()Z", "j", "(Z)V", "valid", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class g {

        /* renamed from: a, reason: from kotlin metadata */
        public int minX;

        /* renamed from: b, reason: from kotlin metadata */
        public int minY;

        /* renamed from: c, reason: from kotlin metadata */
        public int maxX;

        /* renamed from: d, reason: from kotlin metadata */
        public int maxY;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean valid;

        /* renamed from: a, reason: from getter */
        public final int getMaxX() {
            return this.maxX;
        }

        /* renamed from: b, reason: from getter */
        public final int getMaxY() {
            return this.maxY;
        }

        /* renamed from: c, reason: from getter */
        public final int getMinX() {
            return this.minX;
        }

        /* renamed from: d, reason: from getter */
        public final int getMinY() {
            return this.minY;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getValid() {
            return this.valid;
        }

        public final void f(int i) {
            this.maxX = i;
        }

        public final void g(int i) {
            this.maxY = i;
        }

        public final void h(int i) {
            this.minX = i;
        }

        public final void i(int i) {
            this.minY = i;
        }

        public final void j(boolean z) {
            this.valid = z;
        }

        @NotNull
        public final Rect k() {
            if (!this.valid) {
                return new Rect(0, 0, 0, 0, false);
            }
            int i = this.minX;
            int i2 = this.minY;
            return new Rect(i, i2, (this.maxX - i) + 1, (this.maxY - i2) + 1, true);
        }
    }

    public a(@NotNull f3a imagePixelDecoder) {
        Intrinsics.checkNotNullParameter(imagePixelDecoder, "imagePixelDecoder");
        this.imagePixelDecoder = imagePixelDecoder;
        this.bgFolder = "";
        this.fgFolder = "";
        this.fps = 25;
        this.transparentThreshold = 10;
        this.opaqueThreshold = UserInfoProto$UserInfoCmdId.CID_RECEIVER_USER_INFO_FROM_DEVICE_VALUE;
        this.payload = new byte[0];
        this.validatePass = true;
        this.validateReport = "";
    }

    /* renamed from: A, reason: from getter */
    public final boolean getValidatePass() {
        return this.validatePass;
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final String getValidateReport() {
        return this.validateReport;
    }

    public final void c(g acc, ujb fg) {
        int width = fg.getWidth();
        int i = fg.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
        byte[] pixelData = fg.getPixelData();
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * width * 4;
            for (int i4 = 0; i4 < width; i4++) {
                if ((pixelData[(i4 * 4) + i3 + 3] & 255) >= this.transparentThreshold) {
                    if (acc.getValid()) {
                        if (i4 < acc.getMinX()) {
                            acc.h(i4);
                        }
                        if (i4 > acc.getMaxX()) {
                            acc.f(i4);
                        }
                        if (i2 < acc.getMinY()) {
                            acc.i(i2);
                        }
                        if (i2 > acc.getMaxY()) {
                            acc.g(i2);
                        }
                    } else {
                        acc.h(i4);
                        acc.f(i4);
                        acc.i(i2);
                        acc.g(i2);
                        acc.j(true);
                    }
                }
            }
        }
    }

    public final void d(byte[] mask, ujb fg, Rect rect) {
        int width = fg.getWidth();
        byte[] pixelData = fg.getPixelData();
        int h = rect.getH();
        for (int i = 0; i < h; i++) {
            int y = (rect.getY() + i) * width * 4;
            int w = rect.getW();
            for (int i2 = 0; i2 < w; i2++) {
                if ((pixelData[((rect.getX() + i2) * 4) + y + 3] & 255) <= this.opaqueThreshold) {
                    mask[(rect.getW() * i) + i2] = 0;
                }
            }
        }
    }

    public final String e(List<ujb> bgFrames, List<ujb> fgFrames, Pair<String, String> staticPair) {
        ujb ujbVarA = this.imagePixelDecoder.a(staticPair.getFirst());
        ujb ujbVarA2 = this.imagePixelDecoder.a(staticPair.getSecond());
        if (ujbVarA == null || ujbVarA2 == null) {
            return "静态帧读取失败: " + ((Object) staticPair.getFirst()) + " / " + ((Object) staticPair.getSecond());
        }
        int width = ((ujb) CollectionsKt.first((List) bgFrames)).getWidth();
        int i = ((ujb) CollectionsKt.first((List) bgFrames)).getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
        if (ujbVarA.getWidth() != width || ujbVarA.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i || ujbVarA2.getWidth() != width || ujbVarA2.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i) {
            return "静态帧尺寸不一致: " + ((Object) staticPair.getFirst()) + " / " + ((Object) staticPair.getSecond());
        }
        int i2 = width * i * 4;
        if (ujbVarA.getPixelData().length >= i2 && ujbVarA2.getPixelData().length >= i2) {
            bgFrames.add(ujbVarA);
            fgFrames.add(ujbVarA2);
            return null;
        }
        return "静态帧读取失败: " + ((Object) staticPair.getFirst()) + " / " + ((Object) staticPair.getSecond());
    }

    public final int f(int a, int r, int g2, int b) {
        return ((a >>> 4) << 12) | ((r >>> 4) << 8) | ((g2 >>> 4) << 4) | (b >>> 4);
    }

    public final String g(int width, int height, Rect rect, List<byte[]> payloads) {
        int size = payloads.size();
        alb albVar = new alb(null, 1, null);
        albVar.d(l);
        albVar.h(2);
        albVar.h(width);
        albVar.h(height);
        albVar.h(size);
        albVar.c(this.fps);
        albVar.c(1);
        albVar.c(rect.getValid() ? 1 : 0);
        albVar.g(17);
        if (rect.getValid()) {
            albVar.h(rect.getX());
            albVar.h(rect.getY());
            albVar.h(rect.getW());
            albVar.h(rect.getH());
        }
        byte[] bArrB = albVar.b();
        int length = bArrB.length + (size * 8);
        alb albVar2 = new alb(null, 1, null);
        int length2 = 0;
        for (byte[] bArr : payloads) {
            albVar2.f(length + length2);
            albVar2.f(bArr.length);
            length2 += bArr.length;
        }
        byte[] bArrB2 = albVar2.b();
        alb albVar3 = new alb(null, 1, null);
        Iterator<byte[]> it = payloads.iterator();
        while (it.hasNext()) {
            albVar3.d(it.next());
        }
        byte[] bArrB3 = albVar3.b();
        alb albVar4 = new alb(null, 1, null);
        albVar4.d(bArrB);
        albVar4.d(bArrB2);
        albVar4.d(bArrB3);
        this.payload = albVar4.b();
        this.totalFrameCount = size;
        return null;
    }

    @Nullable
    public final String h(@Nullable Pair<String, String> segmentStaticAbs) {
        String strE;
        this.payload = new byte[0];
        this.totalFrameCount = 0;
        e eVarU = u();
        if (eVarU.getErrorMessage() != null) {
            return eVarU.getErrorMessage();
        }
        List<ujb> mutableList = CollectionsKt.toMutableList((Collection) eVarU.a());
        List<ujb> mutableList2 = CollectionsKt.toMutableList((Collection) eVarU.c());
        if (mutableList.isEmpty() || mutableList2.isEmpty()) {
            return null;
        }
        return (segmentStaticAbs == null || (strE = e(mutableList, mutableList2, segmentStaticAbs)) == null) ? r(mutableList, mutableList2) : strE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] i(ujb bg, ujb fg, Rect rect, byte[] staticOpaqueMask) {
        byte[] bArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte[] bArr2 = staticOpaqueMask;
        byte[] bArrL = l(fg, rect);
        int width = bg.getWidth();
        int i6 = bg.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
        byte[] pixelData = bg.getPixelData();
        byte[] pixelData2 = fg.getPixelData();
        alb albVar = new alb(null, 1, null);
        alb albVar2 = new alb(null, 1, null);
        alb albVar3 = new alb(null, 1, null);
        alb albVar4 = new alb(null, 1, null);
        int i7 = 0;
        while (i7 < i6) {
            int i8 = i7 * width * 4;
            int i9 = 0;
            while (i9 < width) {
                int i10 = i8 + (i9 * 4);
                int i11 = pixelData[i10] & 255;
                int i12 = i10 + 1;
                int i13 = pixelData[i12] & 255;
                int i14 = i10 + 2;
                byte[] bArr3 = pixelData2;
                int i15 = pixelData[i14] & 255;
                int i16 = bArr3[i10] & 255;
                int i17 = bArr3[i12] & 255;
                int i18 = width;
                int i19 = bArr3[i14] & 255;
                int i20 = i6;
                int i21 = bArr3[i10 + 3] & 255;
                if (rect.getValid()) {
                    bArr = pixelData;
                    if (i9 >= rect.getX() && i9 < rect.getX() + rect.getW() && i7 >= rect.getY() && i7 < rect.getY() + rect.getH()) {
                        int iN = n(i21);
                        if ((bArr2.length == 0) || bArr2[((i7 - rect.getY()) * rect.getW()) + (i9 - rect.getX())] == 0) {
                            i = i13;
                            i2 = i15;
                            i3 = i11;
                            i4 = iN;
                        } else {
                            i4 = iN;
                            i = 0;
                            i2 = 0;
                            i3 = 0;
                        }
                    }
                    if (i4 == 0) {
                        i5 = i9;
                        if (i4 != 1) {
                            albVar3.h(f(i21, i16, i17, i19));
                            albVar4.h(v(i3, i, i2));
                        } else {
                            albVar2.h(v(i16, i17, i19));
                        }
                    } else {
                        i5 = i9;
                        albVar.h(v(i3, i, i2));
                    }
                    i9 = i5 + 1;
                    bArr2 = staticOpaqueMask;
                    pixelData = bArr;
                    width = i18;
                    i6 = i20;
                    pixelData2 = bArr3;
                } else {
                    bArr = pixelData;
                }
                i = i13;
                i2 = i15;
                i3 = i11;
                i4 = 0;
                if (i4 == 0) {
                }
                i9 = i5 + 1;
                bArr2 = staticOpaqueMask;
                pixelData = bArr;
                width = i18;
                i6 = i20;
                pixelData2 = bArr3;
            }
            i7++;
            bArr2 = staticOpaqueMask;
        }
        byte[] bArrB = albVar.b();
        byte[] bArrB2 = albVar2.b();
        byte[] bArrB3 = albVar3.b();
        byte[] bArrB4 = albVar4.b();
        byte[] bArrO = o(bArrL);
        byte[] bArrO2 = o(bArrB2);
        byte[] bArrO3 = o(bArrB3);
        byte[] bArrO4 = o(bArrB);
        byte[] bArrO5 = o(bArrB4);
        alb albVar5 = new alb(null, 1, null);
        albVar5.c(1);
        albVar5.f(bArrL.length);
        albVar5.f(bArrO.length);
        albVar5.f(bArrO2.length);
        albVar5.f(bArrO3.length);
        albVar5.f(bArrO4.length);
        albVar5.f(bArrO5.length);
        albVar5.d(bArrO);
        albVar5.d(bArrO2);
        albVar5.d(bArrO3);
        albVar5.d(bArrO4);
        albVar5.d(bArrO5);
        return albVar5.b();
    }

    @Nullable
    public final String j(@NotNull List<Pair<String, String>> states, @NotNull List<Pair<String, String>> segmentStaticAbs) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(segmentStaticAbs, "segmentStaticAbs");
        this.payload = new byte[0];
        this.totalFrameCount = 0;
        this.validatePass = true;
        this.validateReport = "";
        if (states.isEmpty()) {
            return "健康多段素材为空";
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Pair<String, String> pair : states) {
            int i2 = i + 1;
            AnimationFrameLister.ListResult listResultT = t(pair.getFirst());
            if (listResultT.getErrorMessage() != null) {
                return listResultT.getErrorMessage();
            }
            AnimationFrameLister.ListResult listResultT2 = t(pair.getSecond());
            if (listResultT2.getErrorMessage() != null) {
                return listResultT2.getErrorMessage();
            }
            List<String> listB = listResultT.b();
            List<String> listB2 = listResultT2.b();
            if (listB.isEmpty() || listB2.isEmpty()) {
                return "状态 bg/fg 帧目录为空: " + ((Object) pair.getFirst()) + " / " + ((Object) pair.getSecond());
            }
            if (listB.size() != listB2.size()) {
                return "状态 bg/fg 帧数不一致: " + listB.size() + " vs " + listB2.size();
            }
            int size = listB.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(TuplesKt.to(listB.get(i3), listB2.get(i3)));
            }
            if (i < segmentStaticAbs.size()) {
                Pair<String, String> pair2 = segmentStaticAbs.get(i);
                arrayList.add(TuplesKt.to(pair2.getFirst(), pair2.getSecond()));
            }
            i = i2;
        }
        return arrayList.isEmpty() ? "健康多段素材为空" : s(new c(this, arrayList));
    }

    @Nullable
    public final String k(@NotNull List<Pair<String, String>> states, @NotNull List<Pair<String, String>> segmentStaticAbs) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(segmentStaticAbs, "segmentStaticAbs");
        this.payload = new byte[0];
        this.totalFrameCount = 0;
        this.validatePass = true;
        this.validateReport = "";
        if (states.isEmpty()) {
            return "健康多段素材为空";
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Pair<String, String> pair : states) {
            int i2 = i + 1;
            AnimationFrameLister.ListResult listResultT = t(pair.getFirst());
            if (listResultT.getErrorMessage() != null) {
                return listResultT.getErrorMessage();
            }
            AnimationFrameLister.ListResult listResultT2 = t(pair.getSecond());
            if (listResultT2.getErrorMessage() != null) {
                return listResultT2.getErrorMessage();
            }
            List<String> listB = listResultT.b();
            List<String> listB2 = listResultT2.b();
            if (listB.isEmpty() || listB2.isEmpty()) {
                return "状态 composite/mask 帧目录为空: " + ((Object) pair.getFirst()) + " / " + ((Object) pair.getSecond());
            }
            if (listB.size() != listB2.size()) {
                return "状态 composite/mask 帧数不一致: " + listB.size() + " vs " + listB2.size();
            }
            int size = listB.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(TuplesKt.to(listB.get(i3), listB2.get(i3)));
            }
            if (i < segmentStaticAbs.size()) {
                Pair<String, String> pair2 = segmentStaticAbs.get(i);
                arrayList.add(TuplesKt.to(pair2.getFirst(), pair2.getSecond()));
            }
            i = i2;
        }
        if (arrayList.isEmpty()) {
            return "健康多段素材为空";
        }
        com.heytap.facekit.converter.animation.c cVar = new com.heytap.facekit.converter.animation.c(null, 1, null);
        c.g gVar = cVar.new g();
        String strS = s(new C0312a(this, arrayList, cVar, gVar));
        this.validatePass = gVar.c();
        this.validateReport = gVar.b();
        return strS;
    }

    public final byte[] l(ujb fg, Rect rect) {
        if (!rect.getValid()) {
            return new byte[0];
        }
        int width = fg.getWidth();
        byte[] pixelData = fg.getPixelData();
        alb albVar = new alb(null, 1, null);
        ArrayList arrayList = new ArrayList(rect.getW());
        int y = rect.getY() + rect.getH();
        for (int y2 = rect.getY(); y2 < y; y2++) {
            arrayList.clear();
            int i = y2 * width * 4;
            int x = rect.getX() + rect.getW();
            int i2 = -1;
            int i3 = 0;
            for (int x2 = rect.getX(); x2 < x; x2++) {
                int iN = n(pixelData[(x2 * 4) + i + 3] & 255);
                if (i2 != iN || i3 >= 65535) {
                    if (i2 >= 0) {
                        arrayList.add(TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i3)));
                    }
                    i3 = 1;
                    i2 = iN;
                } else {
                    i3++;
                }
            }
            if (i2 >= 0) {
                arrayList.add(TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            albVar.h(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                albVar.c(((Number) pair.getFirst()).intValue());
                albVar.h(((Number) pair.getSecond()).intValue());
            }
        }
        return albVar.b();
    }

    public final byte[] m(List<ujb> fgFrames, Rect rect) {
        int w = rect.getW() * rect.getH();
        byte[] bArr = new byte[w];
        for (int i = 0; i < w; i++) {
            bArr[i] = 1;
        }
        Iterator<ujb> it = fgFrames.iterator();
        while (it.hasNext()) {
            d(bArr, it.next(), rect);
        }
        return bArr;
    }

    public final int n(int alpha) {
        if (alpha < this.transparentThreshold) {
            return 0;
        }
        return alpha > this.opaqueThreshold ? 1 : 2;
    }

    public final byte[] o(byte[] raw) {
        return raw.length == 0 ? new byte[0] : Lz4Compressor.b(Lz4Compressor.a, raw, 0, 2, null);
    }

    public final Rect p(List<ujb> fgFrames) {
        g gVar = new g();
        Iterator<ujb> it = fgFrames.iterator();
        while (it.hasNext()) {
            c(gVar, it.next());
        }
        return gVar.k();
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final byte[] getPayload() {
        return this.payload;
    }

    public final String r(List<ujb> bgFrames, List<ujb> fgFrames) {
        int width = bgFrames.get(0).getWidth();
        int i = bgFrames.get(0).getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
        Rect rectP = p(fgFrames);
        byte[] bArrM = rectP.getValid() ? m(fgFrames, rectP) : new byte[0];
        ArrayList arrayList = new ArrayList(bgFrames.size());
        int size = bgFrames.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(i(bgFrames.get(i2), fgFrames.get(i2), rectP, bArrM));
        }
        return g(width, i, rectP, arrayList);
    }

    public final String s(d provider) {
        byte[] bArr;
        g gVar = new g();
        int size = provider.getSize();
        int width = 0;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ujb ujbVarB = provider.b(i2);
            if (ujbVarB == null) {
                return provider.c(i2);
            }
            if (width == 0) {
                width = ujbVarB.getWidth();
                i = ujbVarB.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
            }
            if (ujbVarB.getWidth() != width || ujbVarB.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i) {
                return provider.d(i2);
            }
            if (ujbVarB.getPixelData().length < width * i * 4) {
                return provider.c(i2);
            }
            c(gVar, ujbVarB);
        }
        Rect rectK = gVar.k();
        if (rectK.getValid()) {
            int w = rectK.getW() * rectK.getH();
            bArr = new byte[w];
            for (int i3 = 0; i3 < w; i3++) {
                bArr[i3] = 1;
            }
            int size2 = provider.getSize();
            for (int i4 = 0; i4 < size2; i4++) {
                ujb ujbVarB2 = provider.b(i4);
                if (ujbVarB2 == null) {
                    return provider.c(i4);
                }
                d(bArr, ujbVarB2, rectK);
            }
        } else {
            bArr = new byte[0];
        }
        ArrayList arrayList = new ArrayList(provider.getSize());
        int size3 = provider.getSize();
        for (int i5 = 0; i5 < size3; i5++) {
            Pair<ujb, ujb> pairE = provider.e(i5);
            if (pairE == null) {
                return provider.a(i5);
            }
            ujb ujbVarComponent1 = pairE.component1();
            ujb ujbVarComponent2 = pairE.component2();
            if (ujbVarComponent1.getWidth() != width || ujbVarComponent1.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i || ujbVarComponent2.getWidth() != width || ujbVarComponent2.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i) {
                return provider.d(i5);
            }
            int i6 = width * i * 4;
            if (ujbVarComponent1.getPixelData().length < i6 || ujbVarComponent2.getPixelData().length < i6) {
                return provider.a(i5);
            }
            arrayList.add(i(ujbVarComponent1, ujbVarComponent2, rectK, bArr));
        }
        return g(width, i, rectK, arrayList);
    }

    public final AnimationFrameLister.ListResult t(String folder) {
        return AnimationFrameLister.a.c(folder);
    }

    public final e u() {
        a aVar = this;
        AnimationFrameLister.ListResult listResultT = aVar.t(aVar.bgFolder);
        if (listResultT.getErrorMessage() != null) {
            return e.INSTANCE.a(listResultT.getErrorMessage());
        }
        AnimationFrameLister.ListResult listResultT2 = aVar.t(aVar.fgFolder);
        if (listResultT2.getErrorMessage() != null) {
            return e.INSTANCE.a(listResultT2.getErrorMessage());
        }
        List<String> listB = listResultT.b();
        List<String> listB2 = listResultT2.b();
        if (listB.size() != listB2.size()) {
            return e.INSTANCE.a("bg/fg 帧数不一致: " + listB.size() + " vs " + listB2.size());
        }
        ArrayList arrayList = new ArrayList(listB.size());
        ArrayList arrayList2 = new ArrayList(listB2.size());
        int size = listB.size();
        int i = 0;
        int width = 0;
        int i2 = 0;
        while (i < size) {
            String str = listB.get(i);
            String str2 = listB2.get(i);
            ujb ujbVarA = aVar.imagePixelDecoder.a(str);
            ujb ujbVarA2 = aVar.imagePixelDecoder.a(str2);
            if (ujbVarA == null || ujbVarA2 == null) {
                return e.INSTANCE.a("图片读取失败: " + str + " / " + str2);
            }
            if (i == 0) {
                width = ujbVarA.getWidth();
                i2 = ujbVarA.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
            }
            if (ujbVarA.getWidth() != width || ujbVarA.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i2 || ujbVarA2.getWidth() != width || ujbVarA2.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i2) {
                return e.INSTANCE.a("存在非统一尺寸帧: " + str + " / " + str2);
            }
            int i3 = width * i2 * 4;
            if (ujbVarA.getPixelData().length < i3 || ujbVarA2.getPixelData().length < i3) {
                return e.INSTANCE.a("图片读取失败: " + str + " / " + str2);
            }
            arrayList.add(ujbVarA);
            arrayList2.add(ujbVarA2);
            i++;
            aVar = this;
        }
        return new e(arrayList, arrayList2, null);
    }

    public final int v(int r, int g2, int b) {
        return ((r >>> 3) << 11) | ((g2 >>> 2) << 5) | (b >>> 3);
    }

    public final void w(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.bgFolder = path;
    }

    public final void x(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.fgFolder = path;
    }

    public final void y(int fps) {
        if (1 <= fps && fps < 31) {
            this.fps = fps;
            return;
        }
        throw new IllegalArgumentException("AniPack fps 越界：实际=" + fps + ",合法=[1,30]");
    }

    public final ujb z(c.b frame) {
        return new ujb(frame.getWidth(), frame.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String(), ImageFormat.RGBA8888.getValue(), frame.getRgba(), false, 16, null);
    }

    public /* synthetic */ a(f3a f3aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new f3a() : f3aVar);
    }
}
