package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieFeatureFlag;
import com.oplus.aiunit.vision.b4c;
import com.oplus.aiunit.vision.r64;
import com.oplus.aiunit.vision.s54;
import com.oplus.aiunit.vision.t2b;
import com.oplus.aiunit.vision.x3b;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class MergePaths implements r64 {
    public final String a;
    public final MergePathsMode b;
    public final boolean c;

    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z) {
        this.a = str;
        this.b = mergePathsMode;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    @Nullable
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        if (lottieDrawable.j0(LottieFeatureFlag.MergePathsApi19)) {
            return new b4c(this);
        }
        t2b.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public MergePathsMode b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
