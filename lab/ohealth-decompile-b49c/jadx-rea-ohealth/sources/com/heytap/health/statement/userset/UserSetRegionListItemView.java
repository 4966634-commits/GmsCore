package com.heytap.health.statement.userset;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.e8o;

/* loaded from: classes11.dex */
public class UserSetRegionListItemView extends RelativeLayout {
    public TextView i;
    public e8o j;

    public UserSetRegionListItemView(Context context) {
        super(context);
    }

    public void a(e8o e8oVar) {
        this.j = e8oVar;
        this.i.setText(e8oVar.b());
    }

    public e8o getData() {
        return this.j;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.i = (TextView) findViewById(R.id.country_name_tv);
    }

    public UserSetRegionListItemView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public UserSetRegionListItemView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
