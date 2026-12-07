package com.oplus.nearx.cloudconfig.datasource;

import com.oplus.aiunit.vision.p96;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes10.dex */
final class DirConfig$conditionDir$2 extends Lambda implements Function0<File> {
    final /* synthetic */ p96 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirConfig$conditionDir$2(p96 p96Var) {
        super(0);
        this.this$0 = p96Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final File invoke() {
        File file = new File(this.this$0.h() + File.separator + this.this$0.conditionDirName);
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }
}
