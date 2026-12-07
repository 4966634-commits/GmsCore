package com.oplus.anim.model.content;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.c4c;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.p2b;
import com.oplus.aiunit.vision.q64;
import com.oplus.aiunit.vision.r54;
import com.oplus.anim.EffectiveAnimationDrawable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class MergePaths implements q64 {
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

    @Override // com.oplus.aiunit.vision.q64
    @Nullable
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        if (effectiveAnimationDrawable.z()) {
            return new c4c(this);
        }
        p2b.c("Animation contains merge paths but they are disabled.");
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
