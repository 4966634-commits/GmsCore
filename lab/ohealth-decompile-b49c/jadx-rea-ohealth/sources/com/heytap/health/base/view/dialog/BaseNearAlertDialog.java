package com.heytap.health.base.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class BaseNearAlertDialog extends AlertDialog {

    public static class Builder extends COUIAlertDialogBuilder {

        public class a implements DialogInterface.OnClickListener {
            public final /* synthetic */ DialogInterface.OnClickListener i;

            public a(DialogInterface.OnClickListener onClickListener) {
                this.i = onClickListener;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface.OnClickListener onClickListener = this.i;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                }
                Builder builder = Builder.this;
                builder.n0(builder.getContext(), dialogInterface);
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public final /* synthetic */ DialogInterface.OnClickListener i;

            public b(DialogInterface.OnClickListener onClickListener) {
                this.i = onClickListener;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface.OnClickListener onClickListener = this.i;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                }
                Builder builder = Builder.this;
                builder.n0(builder.getContext(), dialogInterface);
            }
        }

        public class c implements DialogInterface.OnClickListener {
            public final /* synthetic */ DialogInterface.OnClickListener i;

            public c(DialogInterface.OnClickListener onClickListener) {
                this.i = onClickListener;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface.OnClickListener onClickListener = this.i;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                }
                Builder builder = Builder.this;
                builder.n0(builder.getContext(), dialogInterface);
            }
        }

        public class d implements DialogInterface.OnClickListener {
            public final /* synthetic */ DialogInterface.OnClickListener i;

            public d(DialogInterface.OnClickListener onClickListener) {
                this.i = onClickListener;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface.OnClickListener onClickListener = this.i;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                }
                Builder builder = Builder.this;
                builder.n0(builder.getContext(), dialogInterface);
            }
        }

        public class e implements DialogInterface.OnClickListener {
            public final /* synthetic */ DialogInterface.OnClickListener i;

            public e(DialogInterface.OnClickListener onClickListener) {
                this.i = onClickListener;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface.OnClickListener onClickListener = this.i;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                }
                Builder builder = Builder.this;
                builder.n0(builder.getContext(), dialogInterface);
            }
        }

        public class f implements DialogInterface.OnClickListener {
            public final /* synthetic */ DialogInterface.OnClickListener i;

            public f(DialogInterface.OnClickListener onClickListener) {
                this.i = onClickListener;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface.OnClickListener onClickListener = this.i;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                }
                Builder builder = Builder.this;
                builder.n0(builder.getContext(), dialogInterface);
            }
        }

        public Builder(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n0(Context context, DialogInterface dialogInterface) {
            if (context == null) {
                return;
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
            }
            dialogInterface.dismiss();
        }

        @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
        /* renamed from: T */
        public COUIAlertDialogBuilder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            return super.setNegativeButton(i, new a(onClickListener));
        }

        @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
        /* renamed from: U */
        public COUIAlertDialogBuilder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            return super.setNegativeButton(charSequence, new b(onClickListener));
        }

        @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
        /* renamed from: V */
        public COUIAlertDialogBuilder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
            return super.setNeutralButton(i, new e(onClickListener));
        }

        @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
        /* renamed from: X */
        public COUIAlertDialogBuilder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            return super.setNeutralButton(charSequence, new f(onClickListener));
        }

        @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
        /* renamed from: Y */
        public COUIAlertDialogBuilder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            return super.setPositiveButton(i, new c(onClickListener));
        }

        @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
        /* renamed from: a0 */
        public COUIAlertDialogBuilder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            return super.setPositiveButton(charSequence, new d(onClickListener));
        }

        @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
        @NotNull
        public AlertDialog create() {
            return super.create();
        }
    }
}
