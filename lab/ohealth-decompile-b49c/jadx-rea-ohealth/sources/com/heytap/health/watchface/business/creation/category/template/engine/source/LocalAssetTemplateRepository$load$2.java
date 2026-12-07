package com.heytap.health.watchface.business.creation.category.template.engine.source;

import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParseException;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParser;
import com.oplus.aiunit.vision.TemplateBundle;
import com.oplus.aiunit.vision.TemplateConfig;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ufl;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/kom;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/kom;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.source.LocalAssetTemplateRepository$load$2", f = "LocalAssetTemplateRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLocalAssetTemplateRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalAssetTemplateRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/source/LocalAssetTemplateRepository$load$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
/* loaded from: classes2.dex */
public final class LocalAssetTemplateRepository$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateBundle>, Object> {
    final /* synthetic */ String $configFileName;
    final /* synthetic */ String $overrideRootDir;
    final /* synthetic */ String $templateId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LocalAssetTemplateRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalAssetTemplateRepository$load$2(String str, LocalAssetTemplateRepository localAssetTemplateRepository, String str2, String str3, Continuation<? super LocalAssetTemplateRepository$load$2> continuation) {
        super(2, continuation);
        this.$templateId = str;
        this.this$0 = localAssetTemplateRepository;
        this.$configFileName = str2;
        this.$overrideRootDir = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LocalAssetTemplateRepository$load$2 localAssetTemplateRepository$load$2 = new LocalAssetTemplateRepository$load$2(this.$templateId, this.this$0, this.$configFileName, this.$overrideRootDir, continuation);
        localAssetTemplateRepository$load$2.L$0 = obj;
        return localAssetTemplateRepository$load$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws TemplateParseException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$templateId;
        String strF = null;
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str == null) {
            str = "creation_album_001";
        }
        String strG = this.this$0.g(this.$configFileName);
        String str2 = this.$overrideRootDir;
        if (str2 == null) {
            LocalAssetTemplateRepository localAssetTemplateRepository = this.this$0;
            strF = localAssetTemplateRepository.f(false, localAssetTemplateRepository.assetRoot + "/" + str, new File(new ufl(localAssetTemplateRepository.deviceUnique).H(), str), strG);
        } else {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                File file = new File(str2, strG);
                if (file.exists() && file.canRead()) {
                    hnp.d("LocalAssetTemplateRepo", "load from packaged root override=" + str2);
                    strF = str2;
                }
                if (strF == null) {
                }
            }
        }
        File file2 = new File(strF, strG);
        if (!file2.exists() || !file2.canRead()) {
            throw new IllegalStateException(strG + " missing in " + strF);
        }
        TemplateConfig templateConfigH = TemplateParser.a.h(FilesKt.readText(file2, Charsets.UTF_8));
        hnp.d("LocalAssetTemplateRepo", "load templateId=" + templateConfigH.getTemplateId() + " version=" + templateConfigH.getVersion() + " rootDir=" + strF + " config=" + strG);
        return new TemplateBundle(templateConfigH, strF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateBundle> continuation) {
        return ((LocalAssetTemplateRepository$load$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
