package com.example.data.content

import com.example.data.model.DifficultyLevel
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion

object QuestionBank {

    val allQuestions: List<QuizQuestion> = listOf(
        // ========== MULTIPLE CHOICE — MOTHERBOARD ==========
        QuizQuestion(
            id = "mcq_mb_1",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "کدام فرم فاکتور ابعاد ۳۰۵×۲۴۴ میلی‌متر دارد و فضای بیشتری برای توسعه فراهم می‌کند؟",
            options = listOf("Mini-ITX", "Micro-ATX", "ATX", "Nano-ITX"),
            correctIndex = 2,
            explanation = "استاندارد ATX ابعاد ۳۰۵×۲۴۴ میلی‌متر دارد و معمولاً ۴ بانک حافظه و تا ۷ اسلات توسعه ارائه می‌دهد."
        ),
        QuizQuestion(
            id = "mcq_mb_2",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "اگر یک مادربرد Micro-ATX داشته باشید، در کدام کیس می‌تواند نصب شود؟",
            options = listOf("فقط کیس Mini-ITX", "کیس Micro-ATX و کیس ATX استاندارد", "هیچ کیسی", "فقط لپ‌تاپ"),
            correctIndex = 1,
            explanation = "کیس‌های ATX معمولاً محل پیچ‌های سازگار با Micro-ATX و Mini-ITX را هم دارند."
        ),
        QuizQuestion(
            id = "mcq_mb_3",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "اسلات‌های عمودی که ماژول‌های حافظه رم (RAM) در آن‌ها قرار می‌گیرند چه نام دارند؟",
            options = listOf("PCIe x16", "DIMM Socket", "SATA Port", "EPS 8-pin"),
            correctIndex = 1,
            explanation = "بانک‌های حافظه یا DIMM Socket محل نصب ماژول‌های رم در دسکتاپ هستند."
        ),
        QuizQuestion(
            id = "mcq_mb_4",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "کدام پورت در پنل پشتی مادربرد برای اتصال سیمی به شبکه محلی (Ethernet) به کار می‌رود؟",
            options = listOf("HDMI", "USB-C", "RJ45", "DisplayPort"),
            correctIndex = 2,
            explanation = "درگاه RJ45 رابط استاندارد کابل شبکه جفت‌به‌هم‌تابیده برای Ethernet است."
        ),
        QuizQuestion(
            id = "mcq_mb_5",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "نقش علامت مثلث طلایی گوشه پردازنده و روی سوکت مادربرد چیست؟",
            options = listOf("تنظیم سرعت فن", "ترازبندی صحیح جهت قرار دادن CPU", "تخلیه الکتریسیته ساکن", "نشانگر خمیر حرارتی"),
            correctIndex = 1,
            explanation = "مثلث راهنما (Pin-1) مشخص می‌کند پردازنده تنها در یک جهت صحیح درون سوکت قرار بگیرد."
        ),
        QuizQuestion(
            id = "mcq_mb_6",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "در مادربردهای ۴ اسلاته، برای فعال‌سازی Dual-Channel با دو ماژول رم کدام چیدمان استاندارد است؟",
            options = listOf("A1 و A2", "A1 و B1 فقط در بردهای قدیمی", "A2 و B2", "B1 و B2"),
            correctIndex = 2,
            explanation = "در بیشتر مادربردهای امروزی، نصب در A2 و B2 یک‌پارچگی سیگنال بهتری دارد و دوکاناله را فعال می‌کند."
        ),
        QuizQuestion(
            id = "mcq_mb_7",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "در پلتفرم LGA 1700 اینتل، کدام سری چیپست امکان اورکلاک کامل پردازنده‌های سری K را فراهم می‌کند؟",
            options = listOf("H610", "B760", "Z790", "A620"),
            correctIndex = 2,
            explanation = "سری Z (مانند Z690/Z790) چیپست پرچم‌دار اینتل با پشتیبانی کامل از اورکلاک پردازنده است."
        ),
        QuizQuestion(
            id = "mcq_mb_8",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "کدام اسلات بهترین انتخاب برای نصب کارت گرافیک اصلی است؟",
            options = listOf("بالاترین شکاف PCIe x16 متصل به پردازنده", "شکاف PCIe x1", "اسلات SATA III", "پایین‌ترین شکاف PCIe x4"),
            correctIndex = 0,
            explanation = "بالاترین اسلات PCIe x16 مستقیماً به ۱۶ خط پرسرعت پردازنده متصل است."
        ),
        QuizQuestion(
            id = "mcq_mb_9",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "در طراحی سوکت PGA (مانند AM4)، پین‌های فلزی سوزنی در کجا قرار دارند؟",
            options = listOf("زیر پردازنده", "داخل سوکت مادربرد", "روی کارت گرافیک", "روی هیت‌سینک"),
            correctIndex = 0,
            explanation = "در PGA پین‌ها روی سطح زیرین پردازنده هستند و سوکت دارای سوراخ‌های متناظر است."
        ),
        QuizQuestion(
            id = "mcq_mb_10",
            category = "مادربرد",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.MCQ,
            question = "چرا با افزایش یک نسل PCIe (مثلاً از Gen 3 به Gen 4)، سرعت انتقال داده دو برابر می‌شود؟",
            options = listOf("به‌دلیل دو برابر شدن تعداد پین‌های اسلات", "به‌دلیل دو برابر شدن نرخ داده در هر خط (Lane)", "به‌دلیل افزایش ولتاژ رم", "به‌دلیل کاهش اندازه مادربرد"),
            correctIndex = 1,
            explanation = "در هر نسل جدید PCIe نرخ انتقال داده در هر Lane تقریباً دو برابر می‌شود، در حالی که عرض فیزیکی اسلات تغییر نمی‌کند."
        ),
        QuizQuestion(
            id = "mcq_mb_11",
            category = "مادربرد",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.MCQ,
            question = "کاربرد اصلی دکمه BIOS Flashback در پنل پشتی برخی مادربردها چیست؟",
            options = listOf("افزایش سرعت فن", "به‌روزرسانی بایوس حتی بدون نیاز به CPU یا رم", "تنظیم رنگ RGB", "فرمت کردن هارد دیسک"),
            correctIndex = 1,
            explanation = "BIOS Flashback اجازه می‌دهد فایل بایوس را از طریق فلش USB و بدون نصب پردازنده آپدیت کنید."
        ),
        QuizQuestion(
            id = "mcq_mb_12",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "چرا شیار کلید (Notch) در رم‌های DDR4 و DDR5 در محل متفاوتی قرار دارد؟",
            options = listOf("زیبایی ظاهری", "جلوگیری از نصب فیزیکی رم ناسازگار روی مادربرد", "کاهش قیمت", "افزایش اندازه مادربرد"),
            correctIndex = 1,
            explanation = "قرارگیری متفاوت شیار از آسیب ناشی از نصب اشتباه نسل حافظه متفاوت جلوگیری می‌کند."
        ),
        QuizQuestion(
            id = "mcq_mb_13",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "ابعاد استاندارد مادربرد Mini-ITX چقدر است؟",
            options = listOf("305×244 mm", "244×244 mm", "170×170 mm", "100×100 mm"),
            correctIndex = 2,
            explanation = "Mini-ITX مربعی با ضلع ۱۷۰ میلی‌متر است و برای کیس‌های بسیار کوچک کاربرد دارد."
        ),
        QuizQuestion(
            id = "mcq_mb_14",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "عدم نصب یا اضافه‌بودن پایه برنجی (Standoff) پشت مادربرد چه خطری دارد؟",
            options = listOf("کم شدن حجم رم", "اتصال کوتاه بین مدارهای پشت برد و بدنه فلزی کیس", "کاهش سرعت اینترنت", "نداشتن اثر"),
            correctIndex = 1,
            explanation = "تماس مستقیم لحیم‌های پشت برد با شاسی فلزی کیس باعث اتصال کوتاه و خطر آسیب به مادربرد می‌شود."
        ),
        QuizQuestion(
            id = "mcq_mb_15",
            category = "مادربرد",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.MCQ,
            question = "کدام مورد از وظایف اصلی چیپست (PCH) در معماری‌های جدید محسوب نمی‌شود؟",
            options = listOf("مدیریت پورت‌های USB", "کنترل درگاه‌های SATA", "اجرای مستقیم دستورالعمل‌های ریاضی هسته CPU", "تأمین خطوط PCIe اضافی"),
            correctIndex = 2,
            explanation = "اجرای دستورالعمل‌های محاسباتی بر عهده واحد ALU درون هسته‌های پردازنده است، نه چیپست مادربرد."
        ),

        // ========== MULTIPLE CHOICE — CPU ==========
        QuizQuestion(
            id = "mcq_cpu_1",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "واحد اندازه‌گیری فرکانس کاری پردازنده‌های امروزی معمولاً چیست؟",
            options = listOf("گیگابایت (GB)", "گیگاهرتز (GHz)", "وات (W)", "میلی‌متر (mm)"),
            correctIndex = 1,
            explanation = "فرکانس کاری تعداد چرخه‌های ساعت در ثانیه است و با GHz بیان می‌شود."
        ),
        QuizQuestion(
            id = "mcq_cpu_2",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "کدام حافظه کوچک‌ترین ظرفیت اما بالاترین سرعت را درون پردازنده دارد؟",
            options = listOf("L1 Cache", "L2 Cache", "L3 Cache", "RAM"),
            correctIndex = 0,
            explanation = "کش سطح یک (L1) نزدیک‌ترین حافظه به هسته و سریع‌ترین سطح حافظه نهان است."
        ),
        QuizQuestion(
            id = "mcq_cpu_3",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "واحد اندازه‌گیری توان طراحی حرارتی (TDP) پردازنده کدام است؟",
            options = listOf("هرتز", "وات (W)", "بیت", "نانومتر"),
            correctIndex = 1,
            explanation = "TDP میزان گرمای تولیدی مورد انتظار جهت طراحی خنک‌کننده را بر حسب وات نشان می‌دهد."
        ),
        QuizQuestion(
            id = "mcq_cpu_4",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "پردازنده‌ای با ۶ هسته فیزیکی و فناوری Hyper-Threading/SMT معمولاً چند Thread دارد؟",
            options = listOf("۶ رشته", "۸ رشته", "۱۲ رشته", "۲۴ رشته"),
            correctIndex = 2,
            explanation = "هر هسته فیزیکی با SMT دو رشته منطقی ارائه می‌دهد (۶×۲ = ۱۲)."
        ),
        QuizQuestion(
            id = "mcq_cpu_5",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "پدیده Thermal Throttling در چه شرایطی رخ می‌دهد؟",
            options = listOf("هنگام پر شدن هارد دیسک", "وقتی دمای پردازنده بیش از حد مجاز بالا می‌رود", "در زمان قطع اینترنت", "هنگام خاموش بودن سیستم"),
            correctIndex = 1,
            explanation = "برای جلوگیری از سوختن CPU در دمای بحرانی، فرکانس و ولتاژ به‌صورت خودکار کاهش می‌یابد."
        ),
        QuizQuestion(
            id = "mcq_cpu_6",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "اگر داده مورد نیاز پردازنده در حافظه نهان (Cache) پیدا شود، به این اتفاق چه می‌گویند؟",
            options = listOf("Cache Miss", "Cache Hit", "Clock Boost", "BIOS Reset"),
            correctIndex = 1,
            explanation = "پیدا شدن داده در کش Cache Hit و نیافتن آن Cache Miss نامیده می‌شود."
        ),
        QuizQuestion(
            id = "mcq_cpu_7",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "مهم‌ترین تفاوت هسته‌های P-Core و E-Core در پردازنده‌های هیبریدی چیست؟",
            options = listOf("P-Core پرقدرت‌تر و E-Core کم‌مصرف‌تر است", "هر دو دقیقاً یکسان‌اند", "E-Core فقط برای صداست", "P-Core فقط در حالت بیکاری کار می‌کند"),
            correctIndex = 0,
            explanation = "P-Coreها برای کارهای سنگین و E-Coreها برای کارایی انرژی و وظایف پس‌زمینه طراحی شده‌اند."
        ),
        QuizQuestion(
            id = "mcq_cpu_8",
            category = "پردازنده",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.MCQ,
            question = "عبارت IPC در ارزیابی عملکرد پردازنده بیانگر چیست؟",
            options = listOf("مصرف برق در هر دقیقه", "تعداد دستورالعمل اجراشده در هر چرخه ساعت", "تعداد پورت‌های USB", "سرعت خواندن SSD"),
            correctIndex = 1,
            explanation = "IPC (Instructions Per Cycle) نشان می‌دهد هر هسته در یک چرخه ساعت چقدر کار مفید انجام می‌دهد."
        ),
        QuizQuestion(
            id = "mcq_cpu_9",
            category = "پردازنده",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.MCQ,
            question = "در خرید یک پردازنده هم‌سوکت با مادربرد قدیمی‌تر، کدام عامل نرم‌افزاری باید حتماً بررسی شود؟",
            options = listOf("نسخه BIOS مادربرد", "تصویر پس‌زمینه ویندوز", "مدل ماوس", "رزولوشن وب‌کم"),
            correctIndex = 0,
            explanation = "اگر BIOS مادربرد قدیمی باشد، میکروکد پردازنده جدیدتر را نمی‌شناسد و سیستم تصویر نمی‌دهد."
        ),
        QuizQuestion(
            id = "mcq_cpu_10",
            category = "پردازنده",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.MCQ,
            question = "حافظه نهان پردازنده از چه نوع فناوری حافظه‌ای ساخته می‌شود؟",
            options = listOf("DRAM", "SRAM", "NAND Flash", "HDD Magnetic"),
            correctIndex = 1,
            explanation = "SRAM بسیار سریع‌تر از DRAM است و نیاز به تازه‌سازی مداوم خازن ندارد."
        ),
        QuizQuestion(
            id = "mcq_cpu_11",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "هدف اصلی استفاده از خمیر حرارتی (Thermal Paste) بین پردازنده و هیت‌سینک چیست؟",
            options = listOf("چسباندن دائمی CPU", "بهبود انتقال گرما با پر کردن شکاف‌های میکروسکوپی هوا", "افزایش فرکانس به صورت خودکار", "جلوگیری از ورود گردوغبار"),
            correctIndex = 1,
            explanation = "هوا رسانای ضعیف گرماست؛ خمیر حرارتی جای هوا را بین دو سطح فلزی می‌گیرد."
        ),
        QuizQuestion(
            id = "mcq_cpu_12",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "کدام سطح حافظه نهان معمولاً بین همه هسته‌های پردازنده به‌صورت مشترک استفاده می‌شود؟",
            options = listOf("L1 Instruction", "L1 Data", "L3 Cache", "ثبات AX"),
            correctIndex = 2,
            explanation = "در معماری‌های متداول دسکتاپ، L3 Cache بین تمام هسته‌ها مشترک است."
        ),
        QuizQuestion(
            id = "mcq_cpu_13",
            category = "پردازنده",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.MCQ,
            question = "نصب یک پردازنده بسیار پرمصرف روی مادربرد اقتصادی با مدار VRM ضعیف چه پیامدی دارد؟",
            options = listOf("افزایش عمر باتری", "داغ شدن VRM و کاهش خودکار فرکانس پردازنده", "دو برابر شدن سرعت رم", "تغییر سوکت"),
            correctIndex = 1,
            explanation = "اگر مدار تغذیه نتواند جریان پایدار و خنک تأمین کند، پردازنده به دلیل VRM Throttling افت فرکانس می‌دهد."
        ),
        QuizQuestion(
            id = "mcq_cpu_14",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.MCQ,
            question = "کدام سوکت مربوط به پردازنده‌های جدید AMD با پشتیبانی از DDR5 است؟",
            options = listOf("LGA 1700", "AM4", "AM5", "LGA 1200"),
            correctIndex = 2,
            explanation = "پلتفرم AM5 این شرکت (Ryzen 7000 به بعد) از طراحی LGA و حافظه DDR5 استفاده می‌کند."
        ),
        QuizQuestion(
            id = "mcq_cpu_15",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.MCQ,
            question = "فرکانس Boost Clock در مقایسه با Base Clock چگونه عمل می‌کند؟",
            options = listOf("همیشه پایین‌تر است", "به‌صورت موقت و وابسته به دما/توان بالاتر می‌رود", "فقط در زمان خاموش بودن فن فعال است", "مستقل از دما است"),
            correctIndex = 1,
            explanation = "Boost Clock حداکثر فرکانسی است که پردازنده در شرایط دمایی و توانی مجاز می‌تواند به‌طور موقت به آن برسد."
        ),

        // ========== TRUE / FALSE ==========
        QuizQuestion(
            id = "tf_1",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            question = "مادربرد ATX معمولاً درون کیس کوچک Mini-ITX جا می‌شود.",
            correctIndex = 1, // غلط
            explanation = "غلط! مادربرد ATX بسیار بزرگ‌تر از ابعاد ۱۷۰×۱۷۰ میلی‌متری کیس Mini-ITX است."
        ),
        QuizQuestion(
            id = "tf_2",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            question = "رم‌های DDR4 و DDR5 از نظر الکتریکی و شیار کلید با یکدیگر سازگار نیستند.",
            correctIndex = 0, // صحیح
            explanation = "صحیح! محل شیار (Notch) و ولتاژ کاری این دو نسل متفاوت است."
        ),
        QuizQuestion(
            id = "tf_3",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            question = "کارت PCIe Gen 3 را می‌توان در اسلات PCIe Gen 4 مادربرد نصب کرد و کار می‌کند.",
            correctIndex = 0,
            explanation = "صحیح! استاندارد PCIe سازگاری رو به عقب و جلو دارد و با سرعت نسل پایین‌تر کار می‌کند."
        ),
        QuizQuestion(
            id = "tf_4",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            question = "در سیستم دارای کارت گرافیک مجزا، بهترین کار اتصال مانیتور به پورت HDMI مادربرد است.",
            correctIndex = 1,
            explanation = "غلط! باید مانیتور را به خروجی خود کارت گرافیک مجزا متصل کرد."
        ),
        QuizQuestion(
            id = "tf_5",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            question = "در سوکت LGA پین‌های فلزی ظریف روی خود پردازنده قرار دارند.",
            correctIndex = 1,
            explanation = "غلط! در LGA پین‌ها روی سوکت مادربرد هستند و زیر پردازنده نقاط تماس صاف دارد."
        ),
        QuizQuestion(
            id = "tf_6",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            question = "هیت‌سینک فلزی روی چیپست مادربرد برای خنک‌کاری کنترلر ارتباطات جانبی است.",
            correctIndex = 0,
            explanation = "صحیح! چیپست (PCH) در اثر عبور مداوم داده گرم می‌شود و نیاز به دفع حرارت دارد."
        ),
        QuizQuestion(
            id = "tf_7",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            question = "فرکانس بالاتر همیشه و در تمام نسل‌های مختلف به معنای سرعت بیشتر پردازنده است.",
            correctIndex = 1,
            explanation = "غلط! به دلیل تفاوت در IPC و معماری، ممکن است پردازنده جدیدتر با فرکانس کمتر عملکرد بسیار بهتری داشته باشد."
        ),
        QuizQuestion(
            id = "tf_8",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            question = "حافظه L1 Cache سریع‌ترین و کوچک‌ترین سطح حافظه نهان درون پردازنده است.",
            correctIndex = 0,
            explanation = "صحیح! L1 در نزدیک‌ترین فاصله به واحدهای پردازشی قرار دارد."
        ),
        QuizQuestion(
            id = "tf_9",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            question = "یک رشته منطقی (Thread) دقیقاً همان قدرت محاسباتی یک هسته فیزیکی مستقل را دارد.",
            correctIndex = 1,
            explanation = "غلط! Hyper-Threading یا SMT از منابع خالی یک هسته استفاده می‌کند و معادل هسته فیزیکی کامل نیست."
        ),
        QuizQuestion(
            id = "tf_10",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            question = "مصرف انرژی لحظه‌ای پردازنده‌های مدرن در حالت Boost می‌تواند از مقدار TDP پایه بیشتر شود.",
            correctIndex = 0,
            explanation = "صحیح! به‌طور مثال یک پردازنده با TDP 125W ممکن است در Boost به بیش از 200W برسد."
        ),
        QuizQuestion(
            id = "tf_11",
            category = "پردازنده",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.TRUE_FALSE,
            question = "هم‌سوکت بودن پردازنده با مادربرد به‌تنهایی تضمین می‌کند بدون نیاز به آپدیت بایوس روشن شود.",
            correctIndex = 1,
            explanation = "غلط! نسخه BIOS و پشتیبانی چیپست نیز باید بررسی شوند."
        ),
        QuizQuestion(
            id = "tf_12",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            question = "کندن برچسب پلاستیکی کف خنک‌کننده قبل از تماس با خمیر حرارتی ضروری است.",
            correctIndex = 0,
            explanation = "صحیح! باقی ماندن برچسب مانع انتقال گرما شده و دمای CPU را به شدت بالا می‌برد."
        ),

        // ========== DESCRIPTIVE QUESTIONS (Offline Model Answer + Rubric) ==========
        QuizQuestion(
            id = "desc_1",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.DESCRIPTIVE,
            question = "تفاوت اصلی میان سه فرم فاکتور ATX، Micro-ATX و Mini-ITX را از نظر ابعاد و قابلیت توسعه توضیح دهید.",
            explanation = "پاسخ خود را با پاسخ نمونه مقایسه کنید (ارزیابی آفلاین بدون هوش مصنوعی ابری).",
            modelAnswer = "مادربرد ATX بزرگ‌ترین فرم رایج (۳۰۵×۲۴۴ میلی‌متر) است و بیشترین اسلات توسعه و معمولاً ۴ اسلات رم دارد. Micro-ATX ابعاد ۲۴۴×۲۴۴ میلی‌متر دارد و تعادل خوبی میان قیمت و امکانات (۲ تا ۴ اسلات رم و تا ۴ اسلات توسعه) ایجاد می‌کند. Mini-ITX کوچک‌ترین گزینه (۱۷۰×۱۷۰ میلی‌متر) برای کیس‌های فشرده است و معمولاً ۲ اسلات رم و تنها یک اسلات PCIe x16 دارد.",
            rubricCriteria = listOf(
                "اشاره صحیح به تفاوت ابعاد فیزیکی هر سه استاندارد",
                "بیان تعداد اسلات‌های رم یا توسعه در هر فرم فاکتور",
                "اشاره به سازگاری رو به پایین کیس ATX با بردهای کوچک‌تر"
            )
        ),
        QuizQuestion(
            id = "desc_2",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.DESCRIPTIVE,
            question = "حالت دوکاناله (Dual-Channel) حافظه رم چیست و چگونه باید دو ماژول رم را روی یک مادربرد ۴ اسلاته نصب کرد؟",
            explanation = "ارزیابی بر پایه معیار کلیدی و پاسخ نمونه آفلاین انجام می‌شود.",
            modelAnswer = "حالت دوکاناله اجازه می‌دهد کنترلر حافظه به‌صورت هم‌زمان با دو مسیر مستقل به ماژول‌های رم دسترسی داشته باشد و پهنای باند انتقال داده را تا دو برابر افزایش دهد. روی مادربرد ۴ اسلاته معمولاً باید دو ماژول مشابه را در اسلات‌های A2 و B2 (دوم و چهارم از سمت پردازنده) نصب کنید و تا شنیدن صدای قفل شدن گیره‌ها فشار دهید.",
            rubricCriteria = listOf(
                "توضیح دو برابر شدن پهنای باند حافظه",
                "اشاره به اسلات‌های پیشنهادی A2 و B2",
                "اشاره به مشابه بودن مشخصات ماژول‌ها (ظرفیت/فرکانس)"
            )
        ),
        QuizQuestion(
            id = "desc_3",
            category = "مادربرد",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.DESCRIPTIVE,
            question = "وظیفه چیپست اصلی مادربرد چیست و چه تفاوتی میان سری اقتصادی (H/A)، میان‌رده (B) و پرچم‌دار (Z/X) وجود دارد؟",
            explanation = "پاسخ خود را در پایگاه‌داده محلی ذخیره کنید تا هنرآموز یا خودتان بازبینی کنید.",
            modelAnswer = "چیپست اصلی مدیریت ارتباطات جانبی مانند پورت‌های USB، درگاه‌های SATA، شبکه، صدا و خطوط PCIe فرعی را بر عهده دارد. سری اقتصادی امکانات پایه دارد، سری میان‌رده تعداد مناسبی اسلات M.2 و امکانات روزمره ارائه می‌دهد و سری پرچم‌دار بیشترین خطوط PCIe، پورت‌های پرسرعت و قابلیت اورکلاک کامل پردازنده را فراهم می‌کند.",
            rubricCriteria = listOf(
                "ذکر مدیریت ارتباطات جانبی (USB، SATA، شبکه و خطوط PCIe فرعی)",
                "مقایسه صحیح سه رده چیپست از نظر امکانات و اورکلاک"
            )
        ),
        QuizQuestion(
            id = "desc_4",
            category = "مادربرد",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.DESCRIPTIVE,
            question = "تفاوت ساختاری سوکت LGA و PGA را شرح دهید و یکی از اشتباهات رایج هنگام نصب CPU را بنویسید.",
            explanation = "ذخیره‌سازی آفلاین برای بازبینی هنرآموز.",
            modelAnswer = "در طراحی LGA (مانند LGA 1700 و AM5) پین‌های ظریف روی سوکت مادربرد قرار دارند و زیر پردازنده نقاط تماس صاف است. در PGA (مانند AM4) پین‌های سوزنی زیر پردازنده قرار می‌گیرند. یکی از اشتباهات رایج فشار دادن پردازنده بدون هم‌راستاکردن مثلث طلایی یا انتخاب پردازنده با سوکت ناسازگار است.",
            rubricCriteria = listOf(
                "تعیین دقیق محل پین‌ها در LGA و PGA",
                "ارائه یک مثال واقعی برای هر کدام",
                "ذکر حداقل یک خطای رایج نصب"
            )
        ),
        QuizQuestion(
            id = "desc_5",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.DESCRIPTIVE,
            question = "چرا نمی‌توان تنها بر اساس عدد فرکانس کاری (GHz) دو پردازنده از نسل‌های مختلف را مقایسه کرد؟",
            explanation = "ارزیابی بر پایه معیار فنی.",
            modelAnswer = "عملکرد واقعی هر هسته حاصل ضرب فرکانس کاری در IPC (تعداد دستورالعمل اجراشده در هر چرخه) است. معماری‌های جدیدتر به دلیل بهبود طراحی، کش بزرگ‌تر و پیش‌بینی شاخه بهتر، در هر چرخه کار بیشتری انجام می‌دهند؛ بنابراین یک پردازنده جدیدتر با فرکانس کمتر می‌تواند از یک پردازنده قدیمی با فرکانس بالاتر سریع‌تر باشد.",
            rubricCriteria = listOf(
                "معرفی مفهوم IPC",
                "بیان نقش نسل معماری و سایر عوامل مانند کش و تعداد هسته"
            )
        ),
        QuizQuestion(
            id = "desc_6",
            category = "پردازنده",
            difficulty = DifficultyLevel.INTERMEDIATE,
            type = QuestionType.DESCRIPTIVE,
            question = "سلسله‌مراتب حافظه نهان (L1، L2 و L3) در پردازنده چگونه عمل می‌کند؟",
            explanation = "ذخیره‌سازی محلی جهت بازبینی.",
            modelAnswer = "حافظه نهان از نوع SRAM فوق‌سریع داخل CPU است. L1 کوچک‌ترین و سریع‌ترین سطح و اختصاصی هر هسته است. L2 ظرفیت بیشتر و سرعت کمی کمتر دارد و معمولاً اختصاصی هر هسته است. L3 بزرگ‌ترین سطح (چند ده مگابایت) است و بین تمام هسته‌ها مشترک است. این ساختار باعث می‌شود داده پرمصرف قبل از مراجعه به رم کندتر، با تأخیر بسیار کم در دسترس باشد.",
            rubricCriteria = listOf(
                "ترتیب صحیح ظرفیت و سرعت میان L1، L2 و L3",
                "اشاره به اختصاصی بودن L1 و مشترک بودن L3",
                "توضیح هدف کاهش تأخیر دسترسی نسبت به RAM"
            )
        ),
        QuizQuestion(
            id = "desc_7",
            category = "پردازنده",
            difficulty = DifficultyLevel.ADVANCED,
            type = QuestionType.DESCRIPTIVE,
            question = "پنج شرط اصلی سازگاری هنگام انتخاب یا ارتقای پردازنده روی یک مادربرد را نام ببرید و توضیح دهید.",
            explanation = "پاسخ در پرونده دانش‌آموز ثبت می‌شود.",
            modelAnswer = "۱) سازگاری سوکت (مثل LGA 1700 یا AM5) ۲) پشتیبانی چیپست از آن نسل CPU ۳) هم‌خوانی نسخه BIOS (بایوس قدیمی ممکن است تصویر ندهد) ۴) سازگاری نسل حافظه رم (DDR4 یا DDR5) ۵) کافی بودن مدار تغذیه VRM مادربرد و براکت/توان خنک‌کننده.",
            rubricCriteria = listOf(
                "اشاره به حداقل ۴ مورد از ۵ شرط سازگاری",
                "توضیح روشن درباره نقش نسخه BIOS"
            )
        ),
        QuizQuestion(
            id = "desc_8",
            category = "پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            type = QuestionType.DESCRIPTIVE,
            question = "پدیده Thermal Throttling چیست و چگونه می‌توان از بروز آن در سیستم جلوگیری کرد؟",
            explanation = "پاسخ با معیار استاندارد آفلاین مقایسه می‌شود.",
            modelAnswer = "Thermal Throttling مکانیزم حفاظتی است که هنگام افزایش بیش از حد دمای پردازنده، به‌طور خودکار فرکانس و ولتاژ را پایین می‌آورد تا از آسیب فیزیکی جلوگیری شود. راه‌های پیشگیری شامل استفاده از خنک‌کننده متناسب با توان CPU، نصب صحیح خمیر حرارتی، کندن برچسب کف کولر، گردگیری دوره‌ای و بهبود جریان هوای کیس است.",
            rubricCriteria = listOf(
                "تعریف صحیح کاهش فرکانس/ولتاژ در دمای بحرانی",
                "ارائه حداقل سه روش عملی پیشگیری"
            )
        )
    )

    fun getQuestions(
        category: String,
        difficulty: DifficultyLevel?,
        type: QuestionType?,
        customQuestions: List<QuizQuestion> = emptyList()
    ): List<QuizQuestion> {
        val pool = allQuestions + customQuestions
        return pool.filter { q ->
            val catMatch = category == "جامع" || q.category == category
            val diffMatch = difficulty == null || q.difficulty == difficulty
            val typeMatch = type == null || q.type == type
            catMatch && diffMatch && typeMatch
        }
    }
}
