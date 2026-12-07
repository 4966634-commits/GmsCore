package com.heytap.health.band.widget.ucrop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.f2b;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import com.yalantis.ucrop.util.FileUtils;
import com.yalantis.ucrop.util.ImageHeaderParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class MinBitmapCropTask extends AsyncTask<Void, Void, Throwable> {
    private static final String TAG = "BitmapCropTask";
    private int cropOffsetX;
    private int cropOffsetY;
    private final Bitmap.CompressFormat mCompressFormat;
    private final int mCompressQuality;
    private final WeakReference<Context> mContext;
    private final BitmapCropCallback mCropCallback;
    private final RectF mCropRect;
    private int mCroppedImageHeight;
    private int mCroppedImageWidth;
    private float mCurrentAngle;
    private final RectF mCurrentImageRect;
    private float mCurrentScale;
    private final ExifInfo mExifInfo;
    private final String mImageInputPath;
    private final String mImageOutputPath;
    private int mMaxResultImageSizeX;
    private int mMaxResultImageSizeY;
    private int mMinResultImageSizeX;
    private int mMinResultImageSizeY;
    private Bitmap mViewBitmap;

    public MinBitmapCropTask(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull ImageState imageState, @NonNull MinCropParameters minCropParameters, @Nullable BitmapCropCallback bitmapCropCallback) {
        this.mContext = new WeakReference<>(context);
        this.mViewBitmap = bitmap;
        this.mCropRect = imageState.getCropRect();
        this.mCurrentImageRect = imageState.getCurrentImageRect();
        this.mCurrentScale = imageState.getCurrentScale();
        this.mCurrentAngle = imageState.getCurrentAngle();
        this.mMinResultImageSizeX = minCropParameters.getMinResultImageSizeX();
        this.mMinResultImageSizeY = minCropParameters.getMinResultImageSizeY();
        this.mMaxResultImageSizeX = minCropParameters.getMaxResultImageSizeX();
        this.mMaxResultImageSizeY = minCropParameters.getMaxResultImageSizeY();
        this.mCompressFormat = minCropParameters.getCompressFormat();
        this.mCompressQuality = minCropParameters.getCompressQuality();
        this.mImageInputPath = minCropParameters.getImageInputPath();
        this.mImageOutputPath = minCropParameters.getImageOutputPath();
        this.mExifInfo = minCropParameters.getExifInfo();
        this.mCropCallback = bitmapCropCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean crop() throws Exception {
        boolean z;
        float f;
        float f2;
        boolean z2 = this.mMinResultImageSizeX > 0 && this.mMinResultImageSizeY > 0;
        boolean z3 = this.mMaxResultImageSizeX > 0 && this.mMaxResultImageSizeY > 0;
        if (z2 || z3) {
            float fWidth = this.mCropRect.width() / this.mCurrentScale;
            float fHeight = this.mCropRect.height() / this.mCurrentScale;
            if (z2) {
                int i = this.mMinResultImageSizeX;
                if (fWidth < i || fHeight < this.mMinResultImageSizeY) {
                    f = i / fWidth;
                    f2 = this.mMinResultImageSizeY / fHeight;
                    z = true;
                } else {
                    z = false;
                    f = 0.0f;
                    f2 = 0.0f;
                }
                if (z3) {
                    int i2 = this.mMaxResultImageSizeX;
                    if (fWidth > i2 || fHeight > this.mMaxResultImageSizeY) {
                        f = i2 / fWidth;
                        f2 = this.mMaxResultImageSizeY / fHeight;
                        z = true;
                    }
                }
                if (z) {
                    float fMax = Math.max(f, f2);
                    this.mViewBitmap = Bitmap.createScaledBitmap(this.mViewBitmap, Math.round(r3.getWidth() * fMax), Math.round(this.mViewBitmap.getHeight() * fMax), false);
                    this.mCurrentScale /= fMax;
                }
            }
        }
        if (this.mCurrentAngle != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.mCurrentAngle, this.mViewBitmap.getWidth() / 2, this.mViewBitmap.getHeight() / 2);
            Bitmap bitmap = this.mViewBitmap;
            this.mViewBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.mViewBitmap.getHeight(), matrix, true);
        }
        this.cropOffsetX = Math.round((this.mCropRect.left - this.mCurrentImageRect.left) / this.mCurrentScale);
        this.cropOffsetY = Math.round((this.mCropRect.top - this.mCurrentImageRect.top) / this.mCurrentScale);
        this.mCroppedImageWidth = Math.round(this.mCropRect.width() / this.mCurrentScale);
        int iRound = Math.round(this.mCropRect.height() / this.mCurrentScale);
        this.mCroppedImageHeight = iRound;
        boolean zShouldCrop = shouldCrop(this.mCroppedImageWidth, iRound);
        f2b.o(TAG, "Should crop: " + zShouldCrop);
        if (!zShouldCrop) {
            FileUtils.copyFile(this.mImageInputPath, this.mImageOutputPath);
            return false;
        }
        ExifInterface exifInterface = new ExifInterface(this.mImageInputPath);
        saveImage(Bitmap.createBitmap(this.mViewBitmap, this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight));
        if (this.mCompressFormat.equals(Bitmap.CompressFormat.JPEG)) {
            ImageHeaderParser.copyExif(exifInterface, this.mCroppedImageWidth, this.mCroppedImageHeight, this.mImageOutputPath);
        }
        return true;
    }

    private void saveImage(@NonNull Bitmap bitmap) throws FileNotFoundException {
        Context context = this.mContext.get();
        if (context == null) {
            return;
        }
        OutputStream outputStreamOpenOutputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.mImageOutputPath)));
            bitmap.compress(this.mCompressFormat, this.mCompressQuality, outputStreamOpenOutputStream);
        } finally {
            BitmapLoadUtils.close(outputStreamOpenOutputStream);
        }
    }

    private boolean shouldCrop(int i, int i2) {
        int iRound = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.mMaxResultImageSizeX <= 0 || this.mMaxResultImageSizeY <= 0) {
            float f = iRound;
            if (Math.abs(this.mCropRect.left - this.mCurrentImageRect.left) <= f && Math.abs(this.mCropRect.top - this.mCurrentImageRect.top) <= f && Math.abs(this.mCropRect.bottom - this.mCurrentImageRect.bottom) <= f && Math.abs(this.mCropRect.right - this.mCurrentImageRect.right) <= f && this.mCurrentAngle == 0.0f) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.AsyncTask
    @Nullable
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.mViewBitmap;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.mCurrentImageRect.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            crop();
            this.mViewBitmap = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(@Nullable Throwable th) {
        BitmapCropCallback bitmapCropCallback = this.mCropCallback;
        if (bitmapCropCallback != null) {
            if (th != null) {
                bitmapCropCallback.onCropFailure(th);
            } else {
                this.mCropCallback.onBitmapCropped(Uri.fromFile(new File(this.mImageOutputPath)), this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight);
            }
        }
    }
}
