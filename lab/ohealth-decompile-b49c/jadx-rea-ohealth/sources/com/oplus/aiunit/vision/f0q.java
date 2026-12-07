package com.oplus.aiunit.vision;

import java.io.InputStream;
import java.io.Reader;
import javax.xml.stream.FactoryConfigurationError;
import javax.xml.stream.XMLStreamException;

/* loaded from: classes12.dex */
public abstract class f0q {
    public static f0q c() throws FactoryConfigurationError {
        return (f0q) ae7.c("javax.xml.stream.XMLInputFactory", "com.bea.xml.stream.MXParserFactory");
    }

    public abstract e0q a(InputStream inputStream) throws XMLStreamException;

    public abstract e0q b(Reader reader) throws XMLStreamException;
}
