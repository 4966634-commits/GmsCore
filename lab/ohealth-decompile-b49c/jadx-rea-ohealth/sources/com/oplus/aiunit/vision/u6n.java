package com.oplus.aiunit.vision;

import java.text.MessageFormat;
import java.util.Locale;

/* loaded from: classes9.dex */
public class u6n {
    public MessageFormat a;
    public StringBuilder b = new StringBuilder();

    public u6n(Locale locale, boolean z) {
        if (z) {
            this.a = new MessageFormat("", locale);
        }
    }
}
