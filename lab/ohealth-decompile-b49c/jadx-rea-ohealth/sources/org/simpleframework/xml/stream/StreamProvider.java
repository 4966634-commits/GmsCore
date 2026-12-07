package org.simpleframework.xml.stream;

import com.oplus.aiunit.vision.e0q;
import com.oplus.aiunit.vision.f0q;
import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes6.dex */
class StreamProvider implements Provider {
    private final f0q factory = f0q.c();

    @Override // org.simpleframework.xml.stream.Provider
    public EventReader provide(InputStream inputStream) throws Exception {
        this.factory.a(inputStream);
        return provide((e0q) null);
    }

    @Override // org.simpleframework.xml.stream.Provider
    public EventReader provide(Reader reader) throws Exception {
        this.factory.b(reader);
        return provide((e0q) null);
    }

    private EventReader provide(e0q e0qVar) throws Exception {
        return new StreamReader(e0qVar);
    }
}
