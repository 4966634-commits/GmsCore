package javax.xml.stream;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.mza;

/* loaded from: classes12.dex */
public class XMLStreamException extends Exception {
    protected mza location;
    protected Throwable nested;

    public XMLStreamException() {
    }

    public mza getLocation() {
        return null;
    }

    public Throwable getNestedException() {
        return this.nested;
    }

    public XMLStreamException(String str) {
        super(str);
    }

    public XMLStreamException(Throwable th) {
        this.nested = th;
    }

    public XMLStreamException(String str, Throwable th) {
        super(str);
        this.nested = th;
    }

    public XMLStreamException(String str, mza mzaVar, Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ParseError at [row,col]:[");
        stringBuffer.append(mzaVar.getLineNumber());
        stringBuffer.append(Consistents.CONTACT_DOS);
        stringBuffer.append(mzaVar.getColumnNumber());
        stringBuffer.append("]\n");
        stringBuffer.append("Message: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
        this.nested = th;
    }

    public XMLStreamException(String str, mza mzaVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ParseError at [row,col]:[");
        stringBuffer.append(mzaVar.getLineNumber());
        stringBuffer.append(Consistents.CONTACT_DOS);
        stringBuffer.append(mzaVar.getColumnNumber());
        stringBuffer.append("]\n");
        stringBuffer.append("Message: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }
}
