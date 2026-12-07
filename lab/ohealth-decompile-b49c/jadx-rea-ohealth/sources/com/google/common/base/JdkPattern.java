package com.google.common.base;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.ki3;
import com.oplus.aiunit.vision.qi3;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
final class JdkPattern extends qi3 implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    public static final class a extends ki3 {
        public final Matcher a;

        public a(Matcher matcher) {
            this.a = (Matcher) jse.s(matcher);
        }

        @Override // com.oplus.aiunit.vision.ki3
        public boolean a() {
            return this.a.find();
        }
    }

    public JdkPattern(Pattern pattern) {
        this.pattern = (Pattern) jse.s(pattern);
    }

    @Override // com.oplus.aiunit.vision.qi3
    public int flags() {
        return this.pattern.flags();
    }

    @Override // com.oplus.aiunit.vision.qi3
    public ki3 matcher(CharSequence charSequence) {
        return new a(this.pattern.matcher(charSequence));
    }

    @Override // com.oplus.aiunit.vision.qi3
    public String pattern() {
        return this.pattern.pattern();
    }

    @Override // com.oplus.aiunit.vision.qi3
    public String toString() {
        return this.pattern.toString();
    }
}
