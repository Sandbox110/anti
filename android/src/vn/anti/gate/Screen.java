package vn.anti.gate;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

final class Screen {
    private final Activity activity;
    private final float density;

    private Screen(Activity context) {
        activity = context;
        density = context.getResources().getDisplayMetrics().density;
    }

    static void show(Activity activity, String title, String body,
                     String first, int firstIcon, Runnable primary,
                     String second, int secondIcon, Runnable secondary) {
        Screen ui = new Screen(activity);
        LinearLayout column = ui.page(title, body);
        column.addView(ui.action(first, firstIcon, true, primary), MATCH_PARENT, WRAP_CONTENT);
        if (second != null) {
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT);
            params.topMargin = ui.dp(12);
            column.addView(ui.action(second, secondIcon, false, secondary), params);
        }
    }

    private int dp(int value) { return Math.round(value * density); }

    private TextView label(String text, int size, int color, boolean bold) {
        TextView v = new TextView(activity);
        v.setText(text);
        v.setTextColor(color);
        v.setTextSize(size);
        if (bold) v.setTypeface(Typeface.DEFAULT_BOLD);
        v.setGravity(Gravity.CENTER);
        v.setIncludeFontPadding(false);
        return v;
    }

    private LinearLayout page(String title, String body) {
        int height = activity.getResources().getConfiguration().screenHeightDp;
        int width = activity.getResources().getConfiguration().screenWidthDp;
        boolean compact = height < 650;
        int margin = dp(width < 350 ? 16 : 22);
        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setBackgroundColor(0xff11111d);
        if (Build.VERSION.SDK_INT >= 30) {
            activity.getWindow().setDecorFitsSystemWindows(false);
            scroll.setOnApplyWindowInsetsListener((view, insets) -> {
                android.graphics.Insets bars = insets.getInsets(android.view.WindowInsets.Type.systemBars()
                        | android.view.WindowInsets.Type.displayCutout());
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                return insets;
            });
        }

        LinearLayout column = new LinearLayout(activity);
        column.setOrientation(LinearLayout.VERTICAL);
        column.setGravity(Gravity.CENTER_HORIZONTAL);
        int pad = dp(compact ? 12 : 22);
        column.setPadding(margin, pad, margin, pad);
        scroll.addView(column, new FrameLayout.LayoutParams(width > 480 ? dp(480) : MATCH_PARENT,
                WRAP_CONTENT, Gravity.CENTER_HORIZONTAL));

        LinearLayout header = new LinearLayout(activity);
        header.setGravity(Gravity.CENTER_VERTICAL);
        ImageView mark = new ImageView(activity);
        mark.setImageResource(R.drawable.mark);
        header.addView(mark, dp(26), dp(28));
        TextView name = label("ANTI", 18, 0xfffaf6f3, true);
        name.setLetterSpacing(.18f);
        name.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        name.setPadding(dp(9), 0, 0, 0);
        header.addView(name, new LinearLayout.LayoutParams(0, WRAP_CONTENT, 1));
        header.addView(label("Bản thử 0", 14, 0xffb5afc6, false));
        column.addView(header, MATCH_PARENT, WRAP_CONTENT);

        LinearLayout center = new LinearLayout(activity);
        center.setOrientation(LinearLayout.VERTICAL);
        center.setGravity(Gravity.CENTER);
        center.setPadding(0, dp(12), 0, dp(compact ? 16 : 28));
        column.addView(center, new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT, 1));
        if (height > 500) {
            ImageView art = new ImageView(activity);
            art.setImageResource(R.drawable.door);
            art.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int space = height - (body.length() > 110 ? 505 : 430);
            center.addView(art, MATCH_PARENT, dp(Math.min(264, Math.max(86, space))));
        }
        TextView heading = label(title, compact || width < 350 ? 30 : 36, 0xfffaf6f3, true);
        heading.setLetterSpacing(-.03f);
        heading.setPadding(0, dp(compact ? 6 : 18), 0, dp(10));
        if (Build.VERSION.SDK_INT >= 28) heading.setAccessibilityHeading(true);
        center.addView(heading);
        TextView text = label(body, compact ? 16 : 18, 0xffc4bfd2, false);
        text.setMaxWidth(dp(338));
        text.setBreakStrategy(android.text.Layout.BREAK_STRATEGY_BALANCED);
        text.setLineSpacing(dp(4), 1);
        center.addView(text);
        activity.setContentView(scroll);
        return column;
    }

    private Button action(String text, int icon, boolean primary, Runnable run) {
        Button button = new Button(activity);
        button.setAllCaps(false);
        button.setLetterSpacing(0);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setTextColor(primary ? 0xff27192a : 0xfff0ecfa);
        button.setTextSize(primary ? 20 : 17);
        button.setGravity(Gravity.CENTER);
        button.setMinHeight(dp(primary ? 70 : 56));
        button.setPadding(dp(10), dp(10), dp(10), dp(10));
        button.setStateListAnimator(null);
        GradientDrawable base = new GradientDrawable();
        base.setColor(primary ? 0xffffcca3 : 0xff201e30);
        base.setCornerRadius(dp(18));
        if (!primary) base.setStroke(dp(1), 0xff413d54);
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(
                primary ? 0x35000000 : 0x33ffffff), base, null));
        if (icon != 0) {
            Drawable drawable = activity.getDrawable(icon);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            SpannableString label = new SpannableString("\uFFFC  " + text);
            label.setSpan(new ImageSpan(drawable, Build.VERSION.SDK_INT >= 29
                    ? ImageSpan.ALIGN_CENTER : ImageSpan.ALIGN_BOTTOM), 0, 1,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            button.setText(label);
            button.setContentDescription(text);
        } else button.setText(text);
        button.setOnClickListener(v -> run.run());
        return button;
    }
}
