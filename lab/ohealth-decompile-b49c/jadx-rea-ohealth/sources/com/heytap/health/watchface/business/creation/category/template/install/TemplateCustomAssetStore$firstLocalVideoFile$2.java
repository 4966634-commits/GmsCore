package com.heytap.health.watchface.business.creation.category.template.install;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class TemplateCustomAssetStore$firstLocalVideoFile$2 extends FunctionReferenceImpl implements Function1<String, File> {
    public TemplateCustomAssetStore$firstLocalVideoFile$2(Object obj) {
        super(1, obj, TemplateCustomAssetStore.class, "toLocalFile", "toLocalFile(Ljava/lang/String;)Ljava/io/File;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final File invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((TemplateCustomAssetStore) this.receiver).R(p0);
    }
}
