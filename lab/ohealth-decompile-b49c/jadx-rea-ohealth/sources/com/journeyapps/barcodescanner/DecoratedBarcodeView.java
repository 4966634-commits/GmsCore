package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.client.android.R$id;
import com.google.zxing.client.android.R$layout;
import com.google.zxing.client.android.R$styleable;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.oplus.aiunit.vision.a31;
import com.oplus.aiunit.vision.a85;
import com.oplus.aiunit.vision.b85;
import com.oplus.aiunit.vision.fkc;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.uc5;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.y21;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public class DecoratedBarcodeView extends FrameLayout {
    public BarcodeView i;
    public ViewfinderView j;
    public TextView k;

    public interface a {
    }

    public class b implements y21 {
        public y21 a;

        public b(y21 y21Var) {
            this.a = y21Var;
        }

        @Override // com.oplus.aiunit.vision.y21
        public void a(a31 a31Var) {
            this.a.a(a31Var);
        }

        @Override // com.oplus.aiunit.vision.y21
        public void b(List<v2h> list) {
            Iterator<v2h> it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.j.a(it.next());
            }
            this.a.b(list);
        }
    }

    public DecoratedBarcodeView(Context context) {
        super(context);
        c();
    }

    public void b(y21 y21Var) {
        this.i.I(new b(y21Var));
    }

    public final void c() {
        d(null);
    }

    public final void d(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_view);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.zxing_view_zxing_scanner_layout, R$layout.zxing_barcode_scanner);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R$id.zxing_barcode_surface);
        this.i = barcodeView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.q(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R$id.zxing_viewfinder_view);
        this.j = viewfinderView;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.i);
        this.k = (TextView) findViewById(R$id.zxing_status_view);
    }

    public void e(Intent intent) {
        int intExtra;
        Set<BarcodeFormat> setA = a85.a(intent);
        Map<DecodeHintType, ?> mapA = b85.a(intent);
        CameraSettings cameraSettings = new CameraSettings();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            cameraSettings.i(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            j();
        }
        String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
        String stringExtra2 = intent.getStringExtra("CHARACTER_SET");
        new fkc().e(mapA);
        this.i.setCameraSettings(cameraSettings);
        this.i.setDecoderFactory(new uc5(setA, mapA, stringExtra2, intExtra2));
    }

    public void f() {
        this.i.u();
    }

    public void g() throws InterruptedException {
        this.i.v();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(R$id.zxing_barcode_surface);
    }

    public CameraSettings getCameraSettings() {
        return this.i.getCameraSettings();
    }

    public n85 getDecoderFactory() {
        return this.i.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.k;
    }

    public ViewfinderView getViewFinder() {
        return this.j;
    }

    public void h() {
        this.i.y();
    }

    public void i() {
        this.i.setTorch(false);
    }

    public void j() {
        this.i.setTorch(true);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            j();
            return true;
        }
        if (i == 25) {
            i();
            return true;
        }
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.i.setCameraSettings(cameraSettings);
    }

    public void setDecoderFactory(n85 n85Var) {
        this.i.setDecoderFactory(n85Var);
    }

    public void setStatusText(String str) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(a aVar) {
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(attributeSet);
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d(attributeSet);
    }
}
