package com.heytap.facekit.converter.mcuJsonEncoder.text;

import com.heytap.facekit.converter.context.EncodingMode;
import com.oplus.aiunit.vision.npl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public /* synthetic */ class GroupTextRuleResolver$applyStringPoolRules$1 extends FunctionReferenceImpl implements Function1<String, Integer> {
    final /* synthetic */ EncodingMode $encodingMode;
    final /* synthetic */ String $fontName;
    final /* synthetic */ npl $stringPool;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTextRuleResolver$applyStringPoolRules$1(npl nplVar, EncodingMode encodingMode, String str) {
        super(1, Intrinsics.Kotlin.class, "writeCont", "applyStringPoolRules$writeCont(Lcom/heytap/facekit/converter/context/pool/StringPool;Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/lang/String;Ljava/lang/String;)I", 0);
        this.$stringPool = nplVar;
        this.$encodingMode = encodingMode;
        this.$fontName = str;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Integer invoke(@NotNull String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Integer.valueOf(GroupTextRuleResolver.q(this.$stringPool, this.$encodingMode, this.$fontName, p0));
    }
}
