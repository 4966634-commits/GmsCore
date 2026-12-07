package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.oplus.aiunit.vision.j4b;
import com.oplus.aiunit.vision.j5b;
import com.oplus.aiunit.vision.k5b;
import com.oplus.aiunit.vision.l4b;
import com.oplus.aiunit.vision.p38;
import com.oplus.aiunit.vision.t2b;
import com.oplus.aiunit.vision.t5b;
import com.oplus.aiunit.vision.t9o;
import com.oplus.aiunit.vision.x3b;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0090\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022H\b\u0002\u0010\u0011\u001aB\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aI\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a)\u0010'\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*\u001a5\u0010+\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a1\u0010/\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010.\u001a\u00020-2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100\u001a!\u00104\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u00108\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b8\u00107\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/l4b;", "spec", "", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "cacheKey", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", IpInfo.COLUMN_FAIL_COUNT, "", "previousException", "Lkotlin/coroutines/Continuation;", "", "", "onRetry", "Lcom/airbnb/lottie/compose/LottieCompositionResult;", "r", "(Lcom/oplus/aiunit/vision/l4b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Lcom/airbnb/lottie/compose/LottieCompositionResult;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/x3b;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/l4b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWarmingCache", "Lcom/oplus/aiunit/vision/t5b;", "n", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/l4b;Ljava/lang/String;Z)Lcom/oplus/aiunit/vision/t5b;", ExifInterface.GPS_DIRECTION_TRUE, CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/t5b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composition", "", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/x3b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/j5b;", "asset", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/j5b;Ljava/lang/String;)V", "o", "(Lcom/oplus/aiunit/vision/j5b;)V", "k", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/x3b;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/p38;", FontOption.TYPE_FONT, "q", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/p38;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Typeface;", "typeface", "style", "t", "(Landroid/graphics/Typeface;Ljava/lang/String;)Landroid/graphics/Typeface;", "j", "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lottie-compose_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RememberLottieCompositionKt {

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "c", "kotlin.jvm.PlatformType", "onResult", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class a<T> implements k5b {
        public final /* synthetic */ CancellableContinuation<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super T> cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.k5b
        public final void onResult(T t) {
            if (this.a.isCompleted()) {
                return;
            }
            this.a.resumeWith(Result.m4889constructorimpl(t));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "kotlin.jvm.PlatformType", "e", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 6, 0})
    public static final class b<T> implements k5b {
        public final /* synthetic */ CancellableContinuation<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super T> cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.k5b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onResult(Throwable e) {
            if (this.a.isCompleted()) {
                return;
            }
            CancellableContinuation<T> cancellableContinuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(e, "e");
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(e)));
        }
    }

    public static final <T> Object h(t5b<T> t5bVar, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        t5bVar.d(new a(cancellableContinuationImpl)).c(new b(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final String i(String str) {
        return (StringsKt.isBlank(str) || StringsKt.startsWith$default(str, ".", false, 2, (Object) null)) ? str : Intrinsics.stringPlus(".", str);
    }

    public static final String j(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return StringsKt.endsWith$default((CharSequence) str, '/', false, 2, (Object) null) ? str : Intrinsics.stringPlus(str, "/");
    }

    public static final Object k(Context context, x3b x3bVar, String str, String str2, Continuation<? super Unit> continuation) {
        Object objWithContext;
        return (!x3bVar.g().isEmpty() && (objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RememberLottieCompositionKt$loadFontsFromAssets$2(x3bVar, context, str, str2, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    public static final Object l(Context context, x3b x3bVar, String str, Continuation<? super Unit> continuation) {
        Object objWithContext;
        return (x3bVar.r() && (objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RememberLottieCompositionKt$loadImagesFromAssets$2(x3bVar, context, str, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m(Context context, l4b l4bVar, String str, String str2, String str3, String str4, Continuation<? super x3b> continuation) throws FileNotFoundException {
        RememberLottieCompositionKt$lottieComposition$1 rememberLottieCompositionKt$lottieComposition$1;
        String str5;
        Context context2;
        x3b x3bVar;
        String str6;
        if (continuation instanceof RememberLottieCompositionKt$lottieComposition$1) {
            rememberLottieCompositionKt$lottieComposition$1 = (RememberLottieCompositionKt$lottieComposition$1) continuation;
            int i = rememberLottieCompositionKt$lottieComposition$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                rememberLottieCompositionKt$lottieComposition$1.label = i - Integer.MIN_VALUE;
            } else {
                rememberLottieCompositionKt$lottieComposition$1 = new RememberLottieCompositionKt$lottieComposition$1(continuation);
            }
        }
        Object objH = rememberLottieCompositionKt$lottieComposition$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = rememberLottieCompositionKt$lottieComposition$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            t5b<x3b> t5bVarN = n(context, l4bVar, str4, false);
            if (t5bVarN == null) {
                throw new IllegalArgumentException(("Unable to create parsing task for " + l4bVar + '.').toString());
            }
            rememberLottieCompositionKt$lottieComposition$1.L$0 = context;
            rememberLottieCompositionKt$lottieComposition$1.L$1 = str;
            rememberLottieCompositionKt$lottieComposition$1.L$2 = str2;
            rememberLottieCompositionKt$lottieComposition$1.L$3 = str3;
            rememberLottieCompositionKt$lottieComposition$1.label = 1;
            objH = h(t5bVarN, rememberLottieCompositionKt$lottieComposition$1);
            if (objH != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x3b x3bVar2 = (x3b) rememberLottieCompositionKt$lottieComposition$1.L$0;
                ResultKt.throwOnFailure(objH);
                return x3bVar2;
            }
            x3bVar = (x3b) rememberLottieCompositionKt$lottieComposition$1.L$3;
            str6 = (String) rememberLottieCompositionKt$lottieComposition$1.L$2;
            str5 = (String) rememberLottieCompositionKt$lottieComposition$1.L$1;
            context2 = (Context) rememberLottieCompositionKt$lottieComposition$1.L$0;
            ResultKt.throwOnFailure(objH);
            rememberLottieCompositionKt$lottieComposition$1.L$0 = x3bVar;
            rememberLottieCompositionKt$lottieComposition$1.L$1 = null;
            rememberLottieCompositionKt$lottieComposition$1.L$2 = null;
            rememberLottieCompositionKt$lottieComposition$1.L$3 = null;
            rememberLottieCompositionKt$lottieComposition$1.label = 3;
            return k(context2, x3bVar, str5, str6, rememberLottieCompositionKt$lottieComposition$1) != coroutine_suspended ? coroutine_suspended : x3bVar;
        }
        str3 = (String) rememberLottieCompositionKt$lottieComposition$1.L$3;
        str2 = (String) rememberLottieCompositionKt$lottieComposition$1.L$2;
        str = (String) rememberLottieCompositionKt$lottieComposition$1.L$1;
        context = (Context) rememberLottieCompositionKt$lottieComposition$1.L$0;
        ResultKt.throwOnFailure(objH);
        x3b x3bVar3 = (x3b) objH;
        rememberLottieCompositionKt$lottieComposition$1.L$0 = context;
        rememberLottieCompositionKt$lottieComposition$1.L$1 = str2;
        rememberLottieCompositionKt$lottieComposition$1.L$2 = str3;
        rememberLottieCompositionKt$lottieComposition$1.L$3 = x3bVar3;
        rememberLottieCompositionKt$lottieComposition$1.label = 2;
        if (l(context, x3bVar3, str, rememberLottieCompositionKt$lottieComposition$1) != coroutine_suspended) {
            str5 = str2;
            context2 = context;
            x3bVar = x3bVar3;
            str6 = str3;
            rememberLottieCompositionKt$lottieComposition$1.L$0 = x3bVar;
            rememberLottieCompositionKt$lottieComposition$1.L$1 = null;
            rememberLottieCompositionKt$lottieComposition$1.L$2 = null;
            rememberLottieCompositionKt$lottieComposition$1.L$3 = null;
            rememberLottieCompositionKt$lottieComposition$1.label = 3;
            if (k(context2, x3bVar, str5, str6, rememberLottieCompositionKt$lottieComposition$1) != coroutine_suspended) {
            }
        }
    }

    public static final t5b<x3b> n(Context context, l4b l4bVar, String str, boolean z) throws FileNotFoundException {
        if (l4bVar instanceof l4b.e) {
            return Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__") ? j4b.z(context, ((l4b.e) l4bVar).getResId()) : j4b.A(context, ((l4b.e) l4bVar).getResId(), str);
        }
        if (l4bVar instanceof l4b.f) {
            return Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__") ? j4b.D(context, ((l4b.f) l4bVar).getUrl()) : j4b.E(context, ((l4b.f) l4bVar).getUrl(), str);
        }
        if (l4bVar instanceof l4b.c) {
            if (z) {
                return null;
            }
            l4b.c cVar = (l4b.c) l4bVar;
            FileInputStream fileInputStream = new FileInputStream(cVar.getFileName());
            if (!StringsKt.endsWith$default(cVar.getFileName(), "zip", false, 2, (Object) null)) {
                if (Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__")) {
                    str = cVar.getFileName();
                }
                return j4b.r(fileInputStream, str);
            }
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            if (Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__")) {
                str = cVar.getFileName();
            }
            return j4b.G(zipInputStream, str);
        }
        if (l4bVar instanceof l4b.a) {
            return Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__") ? j4b.n(context, ((l4b.a) l4bVar).getAssetName()) : j4b.o(context, ((l4b.a) l4bVar).getAssetName(), str);
        }
        if (l4bVar instanceof l4b.d) {
            if (Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__")) {
                str = String.valueOf(((l4b.d) l4bVar).getJsonString().hashCode());
            }
            return j4b.x(((l4b.d) l4bVar).getJsonString(), str);
        }
        if (!(l4bVar instanceof l4b.b)) {
            throw new NoWhenBranchMatchedException();
        }
        l4b.b bVar = (l4b.b) l4bVar;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(bVar.getUri());
        if (Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__")) {
            str = bVar.getUri().toString();
        }
        return j4b.r(inputStreamOpenInputStream, str);
    }

    public static final void o(j5b j5bVar) {
        if (j5bVar.b() != null) {
            return;
        }
        String filename = j5bVar.c();
        Intrinsics.checkNotNullExpressionValue(filename, "filename");
        if (!StringsKt.startsWith$default(filename, "data:", false, 2, (Object) null) || StringsKt.indexOf$default((CharSequence) filename, "base64,", 0, false, 6, (Object) null) <= 0) {
            return;
        }
        try {
            String strSubstring = filename.substring(StringsKt.indexOf$default((CharSequence) filename, AbstractJsonLexerKt.COMMA, 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = Opcodes.IF_ICMPNE;
            j5bVar.g(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        } catch (IllegalArgumentException e) {
            t2b.d("data URL did not have correct base64 format.", e);
        }
    }

    public static final void p(Context context, j5b j5bVar, String str) throws IOException {
        if (j5bVar.b() != null || str == null) {
            return;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(Intrinsics.stringPlus(str, j5bVar.c()));
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "try {\n        context.as…, e)\n        return\n    }");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = Opcodes.IF_ICMPNE;
                j5bVar.g(t9o.m(BitmapFactory.decodeStream(inputStreamOpen, null, options), j5bVar.f(), j5bVar.d()));
            } catch (IllegalArgumentException e) {
                t2b.d("Unable to decode image.", e);
            }
        } catch (IOException e2) {
            t2b.d("Unable to open asset.", e2);
        }
    }

    public static final void q(Context context, p38 p38Var, String str, String str2) {
        String str3 = ((Object) str) + ((Object) p38Var.a()) + str2;
        try {
            Typeface typefaceWithDefaultStyle = Typeface.createFromAsset(context.getAssets(), str3);
            try {
                Intrinsics.checkNotNullExpressionValue(typefaceWithDefaultStyle, "typefaceWithDefaultStyle");
                String strC = p38Var.c();
                Intrinsics.checkNotNullExpressionValue(strC, "font.style");
                p38Var.e(t(typefaceWithDefaultStyle, strC));
            } catch (Exception e) {
                t2b.b("Failed to create " + ((Object) p38Var.a()) + " typeface with style=" + ((Object) p38Var.c()) + '!', e);
            }
        } catch (Exception e2) {
            t2b.b("Failed to find typeface in assets with path " + str3 + '.', e2);
        }
    }

    @Composable
    @NotNull
    public static final LottieCompositionResult r(@NotNull l4b spec, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, @Nullable Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        composer.startReplaceableGroup(1388713460);
        String str5 = (i2 & 2) != 0 ? null : str;
        if ((i2 & 4) != 0) {
            str2 = "fonts/";
        }
        String str6 = str2;
        String str7 = (i2 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i2 & 16) != 0 ? "__LottieInternalDefaultCacheKey__" : str4;
        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> rememberLottieCompositionKt$rememberLottieComposition$1 = (i2 & 32) != 0 ? new RememberLottieCompositionKt$rememberLottieComposition$1(null) : function3;
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        int i3 = i & 14;
        composer.startReplaceableGroup(-3686930);
        boolean zChanged = composer.changed(spec);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new LottieCompositionResultImpl(), null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        MutableState mutableState = (MutableState) objRememberedValue;
        int i4 = i3 | ((i >> 9) & 112);
        composer.startReplaceableGroup(-3686552);
        boolean zChanged2 = composer.changed(spec) | composer.changed(str8);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            composer.updateRememberedValue(n(context, spec, str8, true));
        }
        composer.endReplaceableGroup();
        EffectsKt.LaunchedEffect(spec, str8, new RememberLottieCompositionKt$rememberLottieComposition$3(rememberLottieCompositionKt$rememberLottieComposition$1, context, spec, str5, str6, str7, str8, mutableState, null), composer, i4);
        LottieCompositionResultImpl lottieCompositionResultImplS = s(mutableState);
        composer.endReplaceableGroup();
        return lottieCompositionResultImplS;
    }

    public static final LottieCompositionResultImpl s(MutableState<LottieCompositionResultImpl> mutableState) {
        return mutableState.getValue();
    }

    public static final Typeface t(Typeface typeface, String str) {
        int i = 0;
        boolean zContains$default = StringsKt.contains$default((CharSequence) str, (CharSequence) "Italic", false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default((CharSequence) str, (CharSequence) "Bold", false, 2, (Object) null);
        if (zContains$default && zContains$default2) {
            i = 3;
        } else if (zContains$default) {
            i = 2;
        } else if (zContains$default2) {
            i = 1;
        }
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
