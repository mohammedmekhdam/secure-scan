package egypt.mod.secure_scan.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.widget.ImageView;

import androidx.databinding.BindingAdapter;

import com.bumptech.glide.Glide;

import egypt.mod.secure_scan.R;

public class BindingAdapters {

    @BindingAdapter("imageUrl")
    public static void loadImage(ImageView view, String url) {
        Glide.with(view.getContext())
                .load(url)
                .error(R.drawable.baseline_account_circle_24)
                .into(view);
    }

    @BindingAdapter("base64Image")
    public static void loadBase64Image(ImageView imageView, String base64) {
        if (base64 == null || base64.isEmpty()) {
            imageView.setImageResource(R.drawable.baseline_account_circle_24);

            return;
        }
        try {
            if (base64 == null || base64.isEmpty()) return;
            byte[] decodedBytes = Base64.decode(base64, Base64.DEFAULT);
            Bitmap bitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
            imageView.setImageBitmap(bitmap);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(R.drawable.baseline_account_circle_24);

        }
    }
}
