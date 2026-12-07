package com.heytap.health.settings.me.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$styleable;

/* loaded from: classes11.dex */
public class SettingItem extends ConstraintLayout {
    public TextView i;
    public TextView j;
    public COUIHintRedDot k;
    public ImageView l;

    public SettingItem(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.settings_SettingItem);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.settings_SettingItem_settings_title);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.settings_SettingItem_settings_sub_title);
        this.i.setText(string);
        this.j.setText(string2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(Context context) {
        View viewInflate = View.inflate(context, R$layout.settings_item, this);
        this.i = (TextView) viewInflate.findViewById(R$id.settings_title);
        this.j = (TextView) viewInflate.findViewById(R$id.settings_sub_text);
        this.k = (COUIHintRedDot) viewInflate.findViewById(R$id.settings_red_dot);
        this.l = (ImageView) viewInflate.findViewById(R$id.settings_image);
    }
}
