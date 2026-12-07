package com.oplus.vfxsdk.common;

import android.util.Log;
import android.view.Choreographer;
import android.view.animation.PathInterpolator;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.oplus.aiunit.vision.rx9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 [2\u00020\u0001:\u0005\\]^_`B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000eJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0004\b!\u0010 J!\u0010#\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\"¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010'J%\u0010-\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u0019¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R.\u0010@\u001a\u001a\u0012\b\u0012\u00060>R\u00020\u00000=j\f\u0012\b\u0012\u00060>R\u00020\u0000`?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010:R\u0016\u0010E\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010:R\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010HR\u0016\u0010R\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010HR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010V\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR \u0010X\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR&\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006a"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator;", "", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "data", "<init>", "(Lcom/oplus/vfxsdk/common/AnimatorValue;)V", "", "value", TtmlNode.START, TtmlNode.END, "clampValue", "(DDD)D", "", "reset", "()V", "time", "frameUpdate", "(D)V", "seekTo", "seekNext", "playTo", "restart", "play", "stop", "pause", "", RecordCombinedLineChart.KEY_SPEED, "setSpeed", "(F)V", "Lkotlin/Function0;", "cb", "setAnimStartListener", "(Lkotlin/jvm/functions/Function0;)V", "setAnimEndListener", "Lkotlin/Function1;", "setAnimUpdateListener", "(Lkotlin/jvm/functions/Function1;)V", "", "isPlay", "()Z", "isPause", "", "lineName", "", "key", "setAnimKeyValue", "(Ljava/lang/String;IF)V", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "getData", "()Lcom/oplus/vfxsdk/common/AnimatorValue;", "Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "mAnimMode", "Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "getMAnimMode", "()Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "setMAnimMode", "(Lcom/oplus/vfxsdk/common/Animator$AnimMode;)V", "mCurrTime", "D", "mStartTime", "mEndTime", "Ljava/util/ArrayList;", "Lcom/oplus/vfxsdk/common/Animator$a;", "Lkotlin/collections/ArrayList;", "mAnimLines", "Ljava/util/ArrayList;", "mAnimSpeed", UserInfo.SEX_FEMALE, "mSyncPreTime", "mDirection", "I", "mPlayToDirty", "Z", "mPlayToTime", "Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "mAnimStatus", "Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "getMAnimStatus", "()Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "setMAnimStatus", "(Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;)V", "mAnimEndCb", "mAnimStatusChanged", "Lcom/oplus/vfxsdk/common/Animator$c;", "frameCb", "Lcom/oplus/vfxsdk/common/Animator$c;", "mAnimStartListener", "Lkotlin/jvm/functions/Function0;", "mAnimEndListener", "mAnimUpdateListener", "Lkotlin/jvm/functions/Function1;", "Companion", "AnimMode", "AnimaStatus", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class Animator {

    @NotNull
    public static final String TAG = "Animator";

    @NotNull
    private final AnimatorValue data;

    @NotNull
    private final c frameCb;
    private boolean mAnimEndCb;

    @Nullable
    private Function0<Unit> mAnimEndListener;

    @NotNull
    private ArrayList<a> mAnimLines;

    @NotNull
    private AnimMode mAnimMode;
    private float mAnimSpeed;

    @Nullable
    private Function0<Unit> mAnimStartListener;

    @NotNull
    private AnimaStatus mAnimStatus;
    private boolean mAnimStatusChanged;

    @Nullable
    private Function1<? super Float, Unit> mAnimUpdateListener;
    private double mCurrTime;
    private int mDirection;
    private double mEndTime;
    private boolean mPlayToDirty;
    private double mPlayToTime;
    private double mStartTime;
    private double mSyncPreTime;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "", "(Ljava/lang/String;I)V", "LOOP", "REVERSE_LOOP", "ONCE", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnimMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimMode[] $VALUES;
        public static final AnimMode LOOP = new AnimMode("LOOP", 0);
        public static final AnimMode REVERSE_LOOP = new AnimMode("REVERSE_LOOP", 1);
        public static final AnimMode ONCE = new AnimMode("ONCE", 2);

        private static final /* synthetic */ AnimMode[] $values() {
            return new AnimMode[]{LOOP, REVERSE_LOOP, ONCE};
        }

        static {
            AnimMode[] animModeArr$values = $values();
            $VALUES = animModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(animModeArr$values);
        }

        private AnimMode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<AnimMode> getEntries() {
            return $ENTRIES;
        }

        public static AnimMode valueOf(String str) {
            return (AnimMode) Enum.valueOf(AnimMode.class, str);
        }

        public static AnimMode[] values() {
            return (AnimMode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "", "(Ljava/lang/String;I)V", "Play", "Pause", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnimaStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimaStatus[] $VALUES;
        public static final AnimaStatus Play = new AnimaStatus("Play", 0);
        public static final AnimaStatus Pause = new AnimaStatus("Pause", 1);

        private static final /* synthetic */ AnimaStatus[] $values() {
            return new AnimaStatus[]{Play, Pause};
        }

        static {
            AnimaStatus[] animaStatusArr$values = $values();
            $VALUES = animaStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(animaStatusArr$values);
        }

        private AnimaStatus(String str, int i) {
        }

        @NotNull
        public static EnumEntries<AnimaStatus> getEntries() {
            return $ENTRIES;
        }

        public static AnimaStatus valueOf(String str) {
            return (AnimaStatus) Enum.valueOf(AnimaStatus.class, str);
        }

        public static AnimaStatus[] values() {
            return (AnimaStatus[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\"\u0010$\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u0004\u0018\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R\"\u0010-\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b,\u0010#R\"\u00100\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001f\u001a\u0004\b\u001e\u0010!\"\u0004\b/\u0010#R\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00102¨\u00064"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator$a;", "", "Lcom/oplus/vfxsdk/common/AnimLine;", "mAnimLine", "<init>", "(Lcom/oplus/vfxsdk/common/Animator;Lcom/oplus/vfxsdk/common/AnimLine;)V", "", "time", "", "forceSeek", "", "f", "(DZ)V", "", "index", "", "value", CmcdData.STREAMING_FORMAT_HLS, "(IF)V", "", "bezier", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Ljava/lang/Float;)V", "e", "()V", "Lcom/oplus/vfxsdk/common/AnimLine;", "b", "()Lcom/oplus/vfxsdk/common/AnimLine;", "D", "mCurrentTime", "c", UserInfo.SEX_FEMALE, "getMCurrentValue", "()F", "setMCurrentValue", "(F)V", "mCurrentValue", "", "d", "Ljava/lang/String;", "mName", "Lcom/oplus/aiunit/vision/rx9;", "Lcom/oplus/aiunit/vision/rx9;", "mUpdate", "setMStartTime", "mStartTime", "g", "setMEndTime", "mEndTime", "Lcom/oplus/vfxsdk/common/AnimKey;", "[Lcom/oplus/vfxsdk/common/AnimKey;", "mAnimKeys", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\ncom/oplus/vfxsdk/common/Animator$AnimatorLine\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,352:1\n6143#2,2:353\n*S KotlinDebug\n*F\n+ 1 Animator.kt\ncom/oplus/vfxsdk/common/Animator$AnimatorLine\n*L\n37#1:353,2\n*E\n"})
    public final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AnimLine mAnimLine;

        /* renamed from: b, reason: from kotlin metadata */
        public double mCurrentTime;

        /* renamed from: c, reason: from kotlin metadata */
        public float mCurrentValue;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public String mName;

        /* renamed from: e, reason: from kotlin metadata */
        @Nullable
        public final rx9 mUpdate;

        /* renamed from: f, reason: from kotlin metadata */
        public float mStartTime;

        /* renamed from: g, reason: from kotlin metadata */
        public float mEndTime;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public AnimKey[] mAnimKeys;
        public final /* synthetic */ Animator i;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 Animator.kt\ncom/oplus/vfxsdk/common/Animator$AnimatorLine\n*L\n1#1,328:1\n37#2:329\n*E\n"})
        /* renamed from: com.oplus.vfxsdk.common.Animator$a$a, reason: collision with other inner class name */
        public static final class C0599a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((AnimKey) t).getTime()), Float.valueOf(((AnimKey) t2).getTime()));
            }
        }

        public a(@NotNull Animator animator, AnimLine mAnimLine) {
            Intrinsics.checkNotNullParameter(mAnimLine, "mAnimLine");
            this.i = animator;
            this.mAnimLine = mAnimLine;
            this.mName = mAnimLine.getName();
            this.mUpdate = mAnimLine.getUpdate();
            AnimKey[] animKeys = mAnimLine.getAnimKeys();
            this.mAnimKeys = animKeys;
            if (animKeys.length > 1) {
                ArraysKt.sortWith(animKeys, new C0599a());
            }
            this.mStartTime = ((AnimKey) ArraysKt.first(this.mAnimKeys)).getTime();
            this.mEndTime = ((AnimKey) ArraysKt.last(this.mAnimKeys)).getTime();
            this.mCurrentValue = ((AnimKey) ArraysKt.first(this.mAnimKeys)).getValue();
            Log.i("COE_LOGGER", "Animator=>mStartTime " + this.mStartTime + ", mEndTime " + this.mEndTime);
        }

        public static /* synthetic */ void g(a aVar, double d, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            aVar.f(d, z);
        }

        public final void a(Float[] bezier) {
            int length = bezier.length;
            for (int i = 0; i < length; i++) {
                float fFloatValue = 0.0f;
                if (bezier[i].floatValue() >= 0.0f) {
                    fFloatValue = 1.0f;
                    if (bezier[i].floatValue() <= 1.0f) {
                        fFloatValue = bezier[i].floatValue();
                    }
                }
                bezier[i] = Float.valueOf(fFloatValue);
            }
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AnimLine getMAnimLine() {
            return this.mAnimLine;
        }

        /* renamed from: c, reason: from getter */
        public final float getMEndTime() {
            return this.mEndTime;
        }

        /* renamed from: d, reason: from getter */
        public final float getMStartTime() {
            return this.mStartTime;
        }

        public final void e() {
            int length = this.mAnimKeys.length;
            for (int i = 0; i < length; i++) {
                AnimKey animKey = this.mAnimKeys[i];
                if (this.mCurrentTime <= animKey.getTime()) {
                    if (i <= 0) {
                        this.mCurrentValue = animKey.getValue();
                    } else {
                        int i2 = i - 1;
                        float time = this.mAnimKeys[i2].getTime();
                        float value = this.mAnimKeys[i2].getValue();
                        float time2 = (float) ((this.mCurrentTime - time) / (animKey.getTime() - time));
                        Float[] bezier = this.mAnimKeys[i2].getBezier();
                        a(bezier);
                        this.mCurrentValue = value + (new PathInterpolator(bezier[0].floatValue(), bezier[1].floatValue(), bezier[2].floatValue(), bezier[3].floatValue()).getInterpolation(time2) * (animKey.getValue() - value));
                    }
                    rx9 rx9Var = this.mUpdate;
                    if (rx9Var != null) {
                        rx9Var.a(this.mName, Float.valueOf(this.mCurrentValue));
                        return;
                    }
                    return;
                }
                if (this.mCurrentTime > this.mEndTime) {
                    AnimKey animKey2 = (AnimKey) ArraysKt.last(this.mAnimKeys);
                    if (this.mCurrentValue != animKey2.getValue()) {
                        float value2 = animKey2.getValue();
                        this.mCurrentValue = value2;
                        rx9 rx9Var2 = this.mUpdate;
                        if (rx9Var2 != null) {
                            rx9Var2.a(this.mName, Float.valueOf(value2));
                        }
                    }
                }
            }
        }

        public final void f(double time, boolean forceSeek) {
            if (this.mCurrentTime != time || forceSeek) {
                this.mCurrentTime = time;
                e();
            }
        }

        public final void h(int index, float value) {
            this.mAnimKeys[index].setValue(value);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00020\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator$c;", "Landroid/view/Choreographer$FrameCallback;", "Lcom/oplus/vfxsdk/common/Animator;", "animator", "<init>", "(Lcom/oplus/vfxsdk/common/Animator;)V", "", "frameTimeNanos", "", "doFrame", "(J)V", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/ref/WeakReference;", "weakAnimator", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c implements Choreographer.FrameCallback {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<Animator> weakAnimator;

        public c(@NotNull Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.weakAnimator = new WeakReference<>(animator);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            Animator animator = this.weakAnimator.get();
            if (animator == null) {
                return;
            }
            animator.frameUpdate(frameTimeNanos / 1.0E9d);
            if (animator.isPlay()) {
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    }

    public Animator(@NotNull AnimatorValue data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.mAnimMode = AnimMode.ONCE;
        this.mStartTime = Double.MAX_VALUE;
        this.mEndTime = Double.MIN_VALUE;
        this.mAnimLines = new ArrayList<>();
        this.mAnimSpeed = 1.0f;
        this.mSyncPreTime = -1.0d;
        this.mDirection = 1;
        this.mAnimStatus = AnimaStatus.Pause;
        for (AnimLine animLine : data.getAnimLines()) {
            if (animLine.getAnimKeys().length != 0) {
                a aVar = new a(this, animLine);
                if (aVar.getMStartTime() < this.mStartTime) {
                    this.mStartTime = aVar.getMStartTime();
                }
                if (aVar.getMEndTime() > this.mEndTime) {
                    this.mEndTime = aVar.getMEndTime();
                }
                this.mAnimLines.add(aVar);
            }
        }
        this.mCurrTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.frameCb = new c(this);
    }

    private final double clampValue(double value, double start, double end) {
        return value > end ? end : value < start ? start : value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void frameUpdate(double time) {
        Function1<? super Float, Unit> function1;
        double d = this.mSyncPreTime;
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            this.mSyncPreTime = time;
        }
        if (time - this.mSyncPreTime > 0.1d) {
            this.mSyncPreTime = time;
        }
        AnimaStatus animaStatus = this.mAnimStatus;
        AnimaStatus animaStatus2 = AnimaStatus.Play;
        double d3 = animaStatus == animaStatus2 ? time - this.mSyncPreTime : 0.0d;
        int i = this.mDirection;
        if (i == 1) {
            this.mCurrTime += this.mAnimSpeed * d3;
        } else {
            this.mCurrTime -= this.mAnimSpeed * d3;
        }
        double d4 = this.mCurrTime;
        double d5 = this.mEndTime;
        if (d4 > d5 || d4 < AudioStats.AUDIO_AMPLITUDE_NONE) {
            AnimMode animMode = this.mAnimMode;
            if (animMode == AnimMode.LOOP) {
                this.mCurrTime = AudioStats.AUDIO_AMPLITUDE_NONE;
            } else if (animMode == AnimMode.REVERSE_LOOP) {
                this.mDirection = -i;
            } else if (animMode == AnimMode.ONCE) {
                if (d4 > d5) {
                    d2 = d5;
                }
                this.mCurrTime = d2;
                this.mAnimStatus = AnimaStatus.Pause;
                this.mAnimEndCb = true;
            }
        }
        if (this.mPlayToDirty && Math.abs(this.mCurrTime - this.mPlayToTime) < d3 * this.mAnimSpeed * 2.0d) {
            this.mPlayToDirty = false;
            this.mDirection = 1;
            this.mAnimStatus = AnimaStatus.Pause;
            this.mAnimEndCb = true;
        }
        if (this.mAnimStatusChanged && this.mAnimStatus == animaStatus2) {
            this.mAnimStatusChanged = false;
            Function0<Unit> function0 = this.mAnimStartListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            a next = it.next();
            Intrinsics.checkNotNull(next);
            a.g(next, this.mCurrTime, false, 2, null);
        }
        if (this.mAnimStatus == AnimaStatus.Play && (function1 = this.mAnimUpdateListener) != null) {
            function1.invoke(Float.valueOf((float) this.mCurrTime));
        }
        this.mSyncPreTime = time;
        if (this.mAnimEndCb) {
            Function0<Unit> function02 = this.mAnimEndListener;
            if (function02 != null) {
                function02.invoke();
            }
            this.mAnimEndCb = false;
        }
    }

    private final void reset() {
        this.mCurrTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mDirection = 1;
        this.mPlayToDirty = false;
    }

    @NotNull
    public final AnimatorValue getData() {
        return this.data;
    }

    @NotNull
    public final AnimMode getMAnimMode() {
        return this.mAnimMode;
    }

    @NotNull
    public final AnimaStatus getMAnimStatus() {
        return this.mAnimStatus;
    }

    public final boolean isPause() {
        return this.mAnimStatus == AnimaStatus.Pause;
    }

    public final boolean isPlay() {
        return this.mAnimStatus == AnimaStatus.Play;
    }

    public final void pause() {
        this.mAnimStatus = AnimaStatus.Pause;
    }

    public final void play() {
        AnimaStatus animaStatus = this.mAnimStatus;
        AnimaStatus animaStatus2 = AnimaStatus.Play;
        if (animaStatus != animaStatus2) {
            Choreographer.getInstance().postFrameCallback(this.frameCb);
            this.mAnimStatusChanged = true;
        }
        this.mAnimStatus = animaStatus2;
    }

    public final void playTo(double time) {
        play();
        double dClampValue = clampValue(time, this.mStartTime, this.mEndTime);
        this.mDirection = this.mCurrTime < dClampValue ? 1 : -1;
        this.mPlayToDirty = true;
        this.mPlayToTime = dClampValue;
    }

    public final void restart() {
        play();
        reset();
    }

    public final void seekNext() {
        pause();
        double d = this.mCurrTime + 0.016666666666666666d;
        this.mCurrTime = d;
        if (d > this.mEndTime) {
            this.mCurrTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            it.next().f(this.mCurrTime, true);
        }
    }

    public final void seekTo(double time) {
        pause();
        this.mCurrTime = time;
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            it.next().f(time, true);
        }
    }

    public final void setAnimEndListener(@NotNull Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimEndListener = cb;
    }

    public final void setAnimKeyValue(@NotNull String lineName, int key, float value) {
        Intrinsics.checkNotNullParameter(lineName, "lineName");
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (Intrinsics.areEqual(next.getMAnimLine().getName(), lineName)) {
                next.h(key, value);
            }
        }
    }

    public final void setAnimStartListener(@NotNull Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimStartListener = cb;
    }

    public final void setAnimUpdateListener(@NotNull Function1<? super Float, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimUpdateListener = cb;
    }

    public final void setMAnimMode(@NotNull AnimMode animMode) {
        Intrinsics.checkNotNullParameter(animMode, "<set-?>");
        this.mAnimMode = animMode;
    }

    public final void setMAnimStatus(@NotNull AnimaStatus animaStatus) {
        Intrinsics.checkNotNullParameter(animaStatus, "<set-?>");
        this.mAnimStatus = animaStatus;
    }

    public final void setSpeed(float speed) {
        this.mAnimSpeed = speed;
    }

    public final void stop() {
        pause();
    }
}
