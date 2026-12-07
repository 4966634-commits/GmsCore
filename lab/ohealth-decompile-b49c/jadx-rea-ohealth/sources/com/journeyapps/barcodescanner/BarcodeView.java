package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.google.zxing.DecodeHintType;
import com.google.zxing.client.android.R$id;
import com.oplus.aiunit.vision.a31;
import com.oplus.aiunit.vision.k9o;
import com.oplus.aiunit.vision.l85;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.p85;
import com.oplus.aiunit.vision.q85;
import com.oplus.aiunit.vision.uc5;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.y21;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class BarcodeView extends CameraPreview {
    public DecodeMode L;
    public y21 M;
    public q85 Q;
    public n85 R;
    public Handler W;
    public final Handler.Callback d0;

    public enum DecodeMode {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == R$id.zxing_decode_succeeded) {
                a31 a31Var = (a31) message.obj;
                if (a31Var != null && BarcodeView.this.M != null && BarcodeView.this.L != DecodeMode.NONE) {
                    BarcodeView.this.M.a(a31Var);
                    if (BarcodeView.this.L == DecodeMode.SINGLE) {
                        BarcodeView.this.M();
                    }
                }
                return true;
            }
            if (i == R$id.zxing_decode_failed) {
                return true;
            }
            if (i != R$id.zxing_possible_result_points) {
                return false;
            }
            List<v2h> list = (List) message.obj;
            if (BarcodeView.this.M != null && BarcodeView.this.L != DecodeMode.NONE) {
                BarcodeView.this.M.b(list);
            }
            return true;
        }
    }

    public BarcodeView(Context context) {
        super(context);
        this.L = DecodeMode.NONE;
        this.M = null;
        this.d0 = new a();
        J();
    }

    public final l85 G() {
        if (this.R == null) {
            this.R = H();
        }
        p85 p85Var = new p85();
        HashMap map = new HashMap();
        map.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, p85Var);
        l85 l85VarA = this.R.a(map);
        p85Var.b(l85VarA);
        return l85VarA;
    }

    public n85 H() {
        return new uc5();
    }

    public void I(y21 y21Var) {
        this.L = DecodeMode.SINGLE;
        this.M = y21Var;
        K();
    }

    public final void J() {
        this.R = new uc5();
        this.W = new Handler(this.d0);
    }

    public final void K() {
        L();
        if (this.L == DecodeMode.NONE || !t()) {
            return;
        }
        q85 q85Var = new q85(getCameraInstance(), G(), this.W);
        this.Q = q85Var;
        q85Var.i(getPreviewFramingRect());
        this.Q.k();
    }

    public final void L() {
        q85 q85Var = this.Q;
        if (q85Var != null) {
            q85Var.l();
            this.Q = null;
        }
    }

    public void M() {
        this.L = DecodeMode.NONE;
        this.M = null;
        L();
    }

    public n85 getDecoderFactory() {
        return this.R;
    }

    public void setDecoderFactory(n85 n85Var) {
        k9o.a();
        this.R = n85Var;
        q85 q85Var = this.Q;
        if (q85Var != null) {
            q85Var.j(G());
        }
    }

    @Override // com.journeyapps.barcodescanner.CameraPreview
    public void u() {
        L();
        super.u();
    }

    @Override // com.journeyapps.barcodescanner.CameraPreview
    public void x() {
        super.x();
        K();
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = DecodeMode.NONE;
        this.M = null;
        this.d0 = new a();
        J();
    }

    public BarcodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.L = DecodeMode.NONE;
        this.M = null;
        this.d0 = new a();
        J();
    }
}
