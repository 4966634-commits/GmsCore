package com.heytap.facekit.converter.mcuJsonEncoder.text;

import com.heytap.facekit.converter.context.EncodingMode;
import com.oplus.aiunit.vision.LocalizedText;
import com.oplus.aiunit.vision.npl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public /* synthetic */ class GroupTextRuleResolver$applyStringPoolRules$2 extends FunctionReferenceImpl implements Function1<List<? extends LocalizedText>, Integer> {
    final /* synthetic */ EncodingMode $encodingMode;
    final /* synthetic */ String $fontName;
    final /* synthetic */ npl $stringPool;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTextRuleResolver$applyStringPoolRules$2(npl nplVar, EncodingMode encodingMode, String str) {
        super(1, Intrinsics.Kotlin.class, "writeList", "applyStringPoolRules$writeList(Lcom/heytap/facekit/converter/context/pool/StringPool;Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/lang/String;Ljava/util/List;)I", 0);
        this.$stringPool = nplVar;
        this.$encodingMode = encodingMode;
        this.$fontName = str;
    }

    @NotNull
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Integer invoke2(@NotNull List<LocalizedText> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Integer.valueOf(GroupTextRuleResolver.r(this.$stringPool, this.$encodingMode, this.$fontName, p0));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(List<? extends LocalizedText> list) {
        return invoke2((List<LocalizedText>) list);
    }
}
