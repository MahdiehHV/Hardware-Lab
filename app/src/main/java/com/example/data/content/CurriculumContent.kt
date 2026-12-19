package com.example.data.content

import com.example.R
import com.example.data.model.Chapter
import com.example.data.model.ComparisonRow
import com.example.data.model.ComparisonTable
import com.example.data.model.DifficultyLevel
import com.example.data.model.Lesson
import com.example.data.model.LessonCategory
import com.example.data.model.LessonExercise
import com.example.data.model.ReviewQuestion

object CurriculumContent {

    val chapters: List<Chapter> = listOf(
        Chapter(
            number = 1,
            category = LessonCategory.MOTHERBOARD,
            titleFa = "فصل اول: مادربرد",
            titleEn = "Motherboard",
            description = "شناخت فرم فاکتور، چیپست اصلی، سوکت پردازنده، بانک حافظه، اسلات‌های توسعه و درگاه‌های ورودی و خروجی.",
            coverRes = R.drawable.img_motherboard_top
        ),
        Chapter(
            number = 2,
            category = LessonCategory.CPU,
            titleFa = "فصل دوم: پردازنده",
            titleEn = "CPU",
            description = "بررسی فرکانس کاری، تعداد هسته‌ها و رشته‌ها، حافظه نهان، مصرف انرژی و سازگاری پردازنده با مادربرد.",
            coverRes = R.drawable.img_cpu_chip
        )
    )

    val lessons: List<Lesson> = listOf(
        // ==================== CHAPTER 1: MOTHERBOARD ====================
        Lesson(
            id = "mb_form_factor",
            chapterNumber = 1,
            orderInChapter = 1,
            category = LessonCategory.MOTHERBOARD,
            titleFa = "فرم فاکتور",
            titleEn = "Form Factor",
            difficulty = DifficultyLevel.BEGINNER,
            estimatedMinutes = 8,
            imageRes = R.drawable.img_motherboard_top,
            definition = "فرم فاکتور (Form Factor) استانداردی است که ابعاد فیزیکی، محل پیچ‌های نصب (Standoffs)، چیدمان درگاه‌های پشتی و تعداد اسلات‌های توسعه مادربرد را تعیین می‌کند.",
            purposeAndBody = "انتخاب درست فرم فاکتور تضمین می‌کند که مادربرد بدون برخورد با قطعات دیگر، به‌درستی درون کیس (Case) قرار گیرد. رایج‌ترین استانداردهای دسکتاپ عبارت‌اند از ATX، Micro-ATX و Mini-ITX. مادربرد ATX فضای بیشتری برای بانک‌های حافظه، شکاف‌های PCIe و مدار تغذیه (VRM) فراهم می‌کند، در حالی که Mini-ITX برای سیستم‌های کم‌حجم و قابل حمل طراحی شده است.\n\nنکته مهم در مونتاژ: یک کیس ATX معمولاً از مادربردهای کوچک‌تر (Micro-ATX و Mini-ITX) نیز پشتیبانی می‌کند، اما برعکس این موضوع امکان‌پذیر نیست.",
            applications = listOf(
                "انتخاب کیس سازگار پیش از خرید یا مونتاژ سیستم",
                "برآورد تعداد شکاف‌های توسعه و بانک‌های حافظه مورد نیاز",
                "مدیریت گردش هوا و جای‌گیری خنک‌کننده‌های بزرگ و کارت گرافیک"
            ),
            technicalSpecs = listOf(
                "ATX: ابعاد ۳۰۵×۲۴۴ میلی‌متر، معمولاً ۴ اسلات رم و تا ۷ اسلات توسعه",
                "Micro-ATX (mATX): ابعاد ۲۴۴×۲۴۴ میلی‌متر، ۲ تا ۴ اسلات رم و تا ۴ اسلات توسعه",
                "Mini-ITX: ابعاد ۱۷۰×۱۷۰ میلی‌متر، معمولاً ۲ اسلات رم و فقط ۱ اسلات PCIe x16",
                "هم‌راستایی پایه‌های برنجی (Standoffs) زیر برد برای جلوگیری از اتصال کوتاه"
            ),
            realExamples = listOf(
                "ASUS TUF Gaming B760-PLUS (ATX)",
                "Gigabyte B650M DS3H (Micro-ATX)",
                "ASRock B650I Lightning WiFi (Mini-ITX)"
            ),
            commonMistakes = listOf(
                "خرید مادربرد ATX برای کیس‌های کوچک Mini-Tower که فقط از Micro-ATX پشتیبانی می‌کنند.",
                "جا گذاشتن پایه برنجی اضافی در کف کیس که به پشت برد برخورد کرده و اتصال کوتاه می‌سازد.",
                "بی‌توجهی به طول کارت گرافیک نسبت به فضای داخلی کیس‌های Mini-ITX."
            ),
            summary = "فرم فاکتور تعیین‌کننده اندازه مادربرد، محل پیچ‌ها و امکانات توسعه است؛ همیشه سازگاری فرم فاکتور مادربرد و کیس را پیش از مونتاژ بررسی کنید.",
            comparisonTable = ComparisonTable(
                title = "مقایسه استانداردهای رایج فرم فاکتور",
                headers = listOf("ویژگی", "ATX", "Micro-ATX", "Mini-ITX"),
                rows = listOf(
                    ComparisonRow("ابعاد (mm)", listOf("305×244", "244×244", "170×170")),
                    ComparisonRow("اسلات رم", listOf("4 عدد", "2 تا 4", "2 عدد")),
                    ComparisonRow("اسلات توسعه", listOf("تا 7", "تا 4", "1 عدد")),
                    ComparisonRow("کیس سازگار", listOf("Mid/Full", "Mid/Mini", "ITX/همه"))
                )
            ),
            exercise = LessonExercise(
                prompt = "اگر یک کیس Mid-Tower با پشتیبانی از ATX داشته باشید، کدام مادربرد درون آن جا نمی‌شود؟",
                options = listOf("ATX", "Micro-ATX", "Mini-ITX", "E-ATX (در کیس استاندارد محدود)"),
                correctIndex = 3,
                explanation = "کیس‌های ATX استاندارد از Micro-ATX و Mini-ITX پشتیبانی می‌کنند، اما مادربردهای بزرگ‌تر مانند E-ATX ممکن است با فضای کیس تداخل داشته باشند."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("سه مورد از رایج‌ترین فرم فاکتورهای مادربرد دسکتاپ را نام ببرید.", "ATX، Micro-ATX و Mini-ITX."),
                ReviewQuestion("چرا پایه‌های برنجی (Standoffs) باید دقیقاً هم‌راستای سوراخ‌های مادربرد باشند؟", "برای نگهداری مکانیکی صحیح و جلوگیری از تماس مدارهای پشت برد با بدنه فلزی کیس و اتصال کوتاه.")
            )
        ),
        Lesson(
            id = "mb_chipset",
            chapterNumber = 1,
            orderInChapter = 2,
            category = LessonCategory.MOTHERBOARD,
            titleFa = "چیپست اصلی",
            titleEn = "Main Chipset",
            difficulty = DifficultyLevel.INTERMEDIATE,
            estimatedMinutes = 10,
            imageRes = R.drawable.img_motherboard_top,
            definition = "چیپست اصلی (Chipset / PCH) مجموعه‌ای از مدارهای کنترل‌کننده است که وظیفه هماهنگی و مدیریت انتقال داده میان پردازنده، حافظه‌های ذخیره‌سازی، درگاه‌های USB، شبکه و اسلات‌های توسعه فرعی را بر عهده دارد.",
            purposeAndBody = "در معماری‌های امروزی، کنترلر حافظه رم و خطوط اصلی PCIe کارت گرافیک مستقیماً درون پردازنده قرار دارند؛ بنابراین چیپست اصلی نقش «مدیریت ارتباطات جانبی» را ایفا می‌کند و از طریق گذرگاه پرسرعت (مانند DMI در اینتل) به پردازنده متصل می‌شود.\n\nچیپست معمولاً در بخش پایین سمت راست مادربرد و زیر یک هیت‌سینک فلزی قرار می‌گیرد تا گرمای ناشی از انتقال داده‌ها را دفع کند. سری چیپست تعیین می‌کند که مادربرد چه تعداد پورت USB پرسرعت، درگاه SATA، اسلات M.2 و قابلیت اورکلاک داشته باشد.",
            applications = listOf(
                "مدیریت پورت‌های USB، SATA، شبکه (LAN) و صدا",
                "تأمین خطوط PCIe اضافی برای کارت‌های توسعه و حافظه‌های M.2",
                "تعیین امکان اورکلاک پردازنده و سطح پشتیبانی از رم‌های سریع"
            ),
            technicalSpecs = listOf(
                "نام‌گذاری اینتل (LGA 1700): سری Z (پرچم‌دار/اورکلاک)، B (میان‌رده)، H (اقتصادی)",
                "نام‌گذاری AMD (AM5): سری X (پرچم‌دار)، B (میان‌رده)، A (اقتصادی)",
                "قرارگیری زیر هیت‌سینک آلومینیومی بدون فن یا با تهویه جریان هوای کیس",
                "اتصال مستقیم به پردازنده از طریق لینک DMI یا PCIe پرسرعت"
            ),
            realExamples = listOf(
                "Intel Z790 / B760 / H610",
                "AMD X670E / B650 / A620"
            ),
            commonMistakes = listOf(
                "انتخاب پردازنده ضریب‌باز (سری K اینتل) همراه با چیپست H610 یا B760 و انتظار اورکلاک کامل پردازنده.",
                "تصور اینکه چیپست مستقیماً سرعت خام محاسبات پردازنده را تعیین می‌کند.",
                "کندن هیت‌سینک چیپست یا مسدود کردن آن با کابل‌های ضخیم که باعث داغ شدن PCH می‌شود."
            ),
            summary = "چیپست اصلی مرکز مدیریت ارتباطات جانبی مادربرد است و تعداد پورت‌ها، اسلات‌های اضافه و پشتیبانی از قابلیت‌هایی مانند اورکلاک را مشخص می‌کند.",
            comparisonTable = ComparisonTable(
                title = "مقایسه رده‌های چیپست دسکتاپ",
                headers = listOf("ویژگی", "اقتصادی (H/A)", "میان‌رده (B)", "پرچم‌دار (Z/X)"),
                rows = listOf(
                    ComparisonRow("اورکلاک CPU", listOf("ندارد", "محدود/ندارد", "کامل")),
                    ComparisonRow("تعداد M.2", listOf("1 تا 2", "2 تا 3", "3 تا 5")),
                    ComparisonRow("خطوط PCIe", listOf("پایه", "متوسط", "حداکثر"))
                )
            ),
            exercise = LessonExercise(
                prompt = "کدام رده از چیپست‌های اینتل به‌صورت کامل از اورکلاک پردازنده پشتیبانی می‌کند؟",
                options = listOf("سری H", "سری B", "سری Z", "سری A"),
                correctIndex = 2,
                explanation = "در پلتفرم اینتل، چیپست‌های سری Z (مانند Z690 و Z790) برای اورکلاک پردازنده‌های سری K و حداکثر امکانات توسعه طراحی شده‌اند."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("وظیفه اصلی چیپست در مادربردهای جدید چیست؟", "مدیریت ارتباطات جانبی شامل پورت‌های USB، درگاه‌های SATA، خطوط PCIe فرعی، صدا و شبکه."),
                ReviewQuestion("چرا روی چیپست یک هیت‌سینک فلزی نصب می‌شود؟", "برای دفع حرارت ناشی از عبور پیوسته داده‌ها و جلوگیری از افت پایداری سیستم.")
            )
        ),
        Lesson(
            id = "mb_cpu_socket",
            chapterNumber = 1,
            orderInChapter = 3,
            category = LessonCategory.MOTHERBOARD,
            titleFa = "سوکت پردازنده",
            titleEn = "CPU Socket",
            difficulty = DifficultyLevel.BEGINNER,
            estimatedMinutes = 9,
            imageRes = R.drawable.img_cpu_chip,
            definition = "سوکت پردازنده (CPU Socket) جایگاه مکانیکی و الکتریکی دقیقی روی مادربرد است که اتصال صدها پین برق و داده را میان پردازنده و برد اصلی برقرار می‌کند.",
            purposeAndBody = "سوکت‌های امروزی معمولاً با مکانیزم ZIF (نصب بدون فشار زیاد) و یک اهرم فلزی طراحی می‌شوند تا پردازنده بدون وارد آوردن نیروی اضافی در جای خود بنشیند.\n\nدو طراحی متداول وجود دارد:\n• LGA (Land Grid Array): پین‌های ظریف روی سوکت مادربرد هستند و زیر پردازنده نقاط تماس طلایی تخت دارد (مانند LGA 1700 و AM5).\n• PGA (Pin Grid Array): پین‌های سوزنی زیر پردازنده قرار دارند و سوکت دارای سوراخ‌های ریز است (مانند AM4).",
            applications = listOf(
                "انتقال توان الکتریکی تنظیم‌شده از مدار VRM به هسته‌های پردازنده",
                "برقراری ارتباط مستقیم بین پردازنده، رم و اسلات گرافیک",
                "تعیین دقیق نسل و برند پردازنده‌های قابل نصب روی مادربرد"
            ),
            technicalSpecs = listOf(
                "LGA 1700: ویژه پردازنده‌های نسل ۱۲، ۱۳ و ۱۴ اینتل",
                "AM5 (LGA 1718): ویژه پردازنده‌های سری Ryzen 7000 به بعد AMD",
                "AM4 (PGA 1331): ویژه نسل‌های پیشین Ryzen در پلتفرم DDR4",
                "مثلث طلایی (Pin-1 Marker) روی گوشه پردازنده و سوکت برای ترازبندی صحیح"
            ),
            realExamples = listOf(
                "سوکت LGA 1700 برای Intel Core i5-13600K",
                "سوکت AM5 برای AMD Ryzen 7 7700X",
                "سوکت AM4 برای AMD Ryzen 5 5600"
            ),
            commonMistakes = listOf(
                "تلاش برای جا زدن پردازنده اینتل در سوکت AMD یا نسل ناسازگار با فشار دست.",
                "هم‌تراز نکردن مثلث طلایی گوشه پردازنده با علامت روی سوکت.",
                "لمس کردن پین‌های بسیار ظریف سوکت LGA با انگشت یا ابزار فلزی."
            ),
            summary = "هر مادربرد تنها از پردازنده‌های هم‌سوکت پشتیبانی می‌کند. هنگام نصب باید مثلث راهنما تراز شود و هیچ فشاری به پردازنده وارد نشود.",
            comparisonTable = ComparisonTable(
                title = "مقایسه طراحی سوکت‌های رایج",
                headers = listOf("ویژگی", "LGA", "PGA", "BGA"),
                rows = listOf(
                    ComparisonRow("محل پین", listOf("روی مادربرد", "زیر پردازنده", "لحیم‌شده")),
                    ComparisonRow("مثال", listOf("LGA1700/AM5", "AM4", "لپ‌تاپ")),
                    ComparisonRow("تعویض‌پذیری", listOf("دارد", "دارد", "ندارد"))
                )
            ),
            exercise = LessonExercise(
                prompt = "در طراحی LGA پین‌های فلزی ظریف در کجا قرار دارند؟",
                options = listOf("زیر پردازنده", "داخل سوکت روی مادربرد", "روی هیت‌سینک", "در اسلات رم"),
                correctIndex = 1,
                explanation = "در معماری LGA (مثل LGA 1700 و AM5) پین‌های فنری ظریف روی سوکت مادربرد تعبیه شده‌اند و سطح زیرین پردازنده صاف است."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("تفاوت اصلی سوکت LGA و PGA چیست؟", "در LGA پین‌ها روی مادربرد و در PGA پین‌ها زیر پردازنده قرار دارند."),
                ReviewQuestion("علامت مثلث طلایی روی گوشه پردازنده چه کاربردی دارد؟", "جهت‌گیری صحیح قرار دادن پردازنده درون سوکت را نشان می‌دهد.")
            )
        ),
        Lesson(
            id = "mb_dimm_socket",
            chapterNumber = 1,
            orderInChapter = 4,
            category = LessonCategory.MOTHERBOARD,
            titleFa = "بانک حافظه",
            titleEn = "DIMM Socket",
            difficulty = DifficultyLevel.BEGINNER,
            estimatedMinutes = 8,
            imageRes = R.drawable.img_motherboard_top,
            definition = "بانک حافظه یا اسلات DIMM (Dual In-line Memory Module) شکاف‌های عمودی باریکی در سمت راست سوکت پردازنده هستند که ماژول‌های حافظه رم (RAM) در آن‌ها نصب می‌شوند.",
            purposeAndBody = "ماژول‌های رم سرعت بسیار بالایی دارند و به‌صورت موقت داده‌ها و برنامه‌های در حال اجرا را برای دسترسی فوری پردازنده نگهداری می‌کنند. هر نسل رم (DDR3، DDR4، DDR5) جایگاه شیار کلید (Notch) متفاوتی دارد تا از نصب اشتباه نسل ناسازگار جلوگیری شود.\n\nبرای فعال‌سازی حالت دوکاناله (Dual-Channel) که پهنای باند حافظه را دو برابر می‌کند، هنگام نصب ۲ ماژول رم روی مادربرد ۴ اسلاته، باید آن‌ها را معمولاً در شکاف‌های A2 و B2 (دوم و چهارم از سمت پردازنده) قرار دهید.",
            applications = listOf(
                "افزایش ظرفیت و پهنای باند حافظه اصلی سیستم",
                "اجرای روان‌تر سیستم‌عامل و نرم‌افزارهای سنگین در حالت Dual-Channel",
                "استفاده از پروفایل‌های XMP / EXPO در بایوس برای رسیدن به فرکانس اسمی"
            ),
            technicalSpecs = listOf(
                "تعداد پین DDR4 و DDR5 دسکتاپ: ۲۸۸ پین اما با محل شیار کلید کاملاً متفاوت",
                "تغییر جهت ولتاژ: DDR4 حدود 1.2V و DDR5 حدود 1.1V",
                "چیدمان دوکاناله استاندارد: اسلات‌های A2 و B2",
                "گیره‌های قفل‌کننده در دو سر اسلات برای تثبیت فیزیکی ماژول"
            ),
            realExamples = listOf(
                "۲×۸GB DDR4-3200 CL16 (Dual-Channel)",
                "۲×۱۶GB DDR5-6000 CL30 (Dual-Channel)"
            ),
            commonMistakes = listOf(
                "نصب دو ماژول رم کنار هم در A1 و A2 که باعث غیرفعال شدن Dual-Channel می‌شود.",
                "جا نزدن کامل رم تا زمانی که صدای «تیک» قفل شدن گیره‌ها شنیده شود.",
                "تلاش برای نصب رم DDR4 روی مادربرد DDR5 با فشار زیاد."
            ),
            summary = "بانک‌های حافظه محل نصب رم هستند. همیشه نسل حافظه را بررسی کنید و برای حداکثر کارایی دو ماژول رم را در حالت دوکاناله (A2 و B2) قرار دهید.",
            comparisonTable = ComparisonTable(
                title = "مقایسه DDR4 و DDR5 دسکتاپ",
                headers = listOf("ویژگی", "DDR4", "DDR5"),
                rows = listOf(
                    ComparisonRow("فرکانس رایج", listOf("2666–3600 MT/s", "4800–6400+ MT/s")),
                    ComparisonRow("ولتاژ پایه", listOf("1.2V", "1.1V")),
                    ComparisonRow("سازگاری اسلات", listOf("شیار اختصاصی", "غیرسازگار با DDR4"))
                )
            ),
            exercise = LessonExercise(
                prompt = "در یک مادربرد با ۴ اسلات رم (A1, A2, B1, B2) برای فعال‌سازی Dual-Channel با دو ماژول، کدام جفت توصیه می‌شود؟",
                options = listOf("A1 و A2", "A2 و B2", "B1 و B2", "فرقی ندارد"),
                correctIndex = 1,
                explanation = "در اکثر مادربردهای استاندارد، نصب دو ماژول رم در اسلات‌های A2 و B2 مسیر سیگنال بهینه‌تری ایجاد کرده و حالت دوکاناله را فعال می‌کند."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("چرا شیار کلید (Notch) در رم DDR4 و DDR5 در محل متفاوتی است؟", "تا از نصب اشتباه یک نسل ناسازگار و آسیب الکتریکی به رم یا مادربرد جلوگیری شود."),
                ReviewQuestion("مزیت نصب رم در حالت Dual-Channel چیست؟", "دو برابر شدن پهنای باند انتقال داده بین رم و پردازنده.")
            )
        ),
        Lesson(
            id = "mb_expansion_slots",
            chapterNumber = 1,
            orderInChapter = 5,
            category = LessonCategory.MOTHERBOARD,
            titleFa = "اسلات‌های توسعه",
            titleEn = "Expansion Slots",
            difficulty = DifficultyLevel.INTERMEDIATE,
            estimatedMinutes = 9,
            imageRes = R.drawable.img_motherboard_top,
            definition = "اسلات‌های توسعه (Expansion Slots) شکاف‌های افقی روی مادربرد هستند که امکان افزودن کارت‌های جانبی مانند کارت گرافیک، کارت صدا، کارت شبکه و درایوهای پرسرعت را فراهم می‌کنند.",
            purposeAndBody = "استاندارد مدرن شکاف‌های توسعه PCI Express (PCIe) است که بر اساس تعداد خطوط داده به اندازه‌های x1، x4، x8 و x16 تقسیم می‌شود. کارت گرافیک همیشه باید در بالاترین شکاف PCIe x16 نصب شود، زیرا این شکاف مستقیماً با ۱۶ خط پرسرعت به پردازنده متصل است.\n\nعلاوه بر شکاف‌های سنتی PCIe، مادربردهای جدید دارای اسلات‌های M.2 نیز هستند که برای نصب مستقیم حافظه‌های پرسرعت NVMe SSD با پروتکل PCIe به کار می‌روند.",
            applications = listOf(
                "نصب کارت گرافیک (GPU) در شکاف PCIe x16 بالایی",
                "افزودن کارت شبکه بی‌سیم، کارت کپچر یا کارت صدای حرفه‌ای در PCIe x1/x4",
                "نصب SSDهای پرسرعت NVMe در درگاه M.2"
            ),
            technicalSpecs = listOf(
                "PCIe x16: بالاترین پهنای باند، مناسب کارت گرافیک (معمولاً تقویت‌شده با روکش فلزی)",
                "PCIe x1: شکاف کوتاه برای کارت‌های کم‌مصرف مثل وای‌فای و USB اضافی",
                "پهنای باند هر نسل تقریباً دو برابر نسل قبل است (Gen 3 → Gen 4 → Gen 5)",
                "سازگاری رو به جلو و عقب: کارت PCIe Gen 3 در اسلات Gen 4 نیز کار می‌کند"
            ),
            realExamples = listOf(
                "کارت گرافیک RTX در شکاف PCIe 4.0 x16",
                "اس‌اس‌دی NVMe در اسلات M.2 Key-M"
            ),
            commonMistakes = listOf(
                "نصب کارت گرافیک در اسلات پایینی مادربرد که سرعت کمتری (x4 از طریق چیپست) دارد.",
                "فراموش کردن آزاد کردن ضامن انتهای اسلات PCIe هنگام درآوردن کارت گرافیک.",
                "نصب اشتباه کارت گرافیک بدون پیچ کردن براکت آن به بدنه کیس."
            ),
            summary = "شکاف‌های PCIe و M.2 امکان ارتقای قابلیت‌های سیستم را فراهم می‌کنند. کارت گرافیک باید همیشه در اسلات PCIe x16 نزدیک‌ترین به پردازنده نصب شود.",
            comparisonTable = ComparisonTable(
                title = "مقایسه پهنای باند تقریبی PCIe x16 در نسل‌ها",
                headers = listOf("نسل PCIe", "پهنای باند x16", "کاربرد رایج"),
                rows = listOf(
                    ComparisonRow("Gen 3.0", listOf("~15.8 GB/s", "سیستم‌های اقتصادی")),
                    ComparisonRow("Gen 4.0", listOf("~31.5 GB/s", "استاندارد فعلی GPU/NVMe")),
                    ComparisonRow("Gen 5.0", listOf("~63.0 GB/s", "سیستم‌های پرچم‌دار"))
                )
            ),
            exercise = LessonExercise(
                prompt = "کدام اسلات PCIe برای نصب کارت گرافیک اصلی بهترین کارایی را دارد؟",
                options = listOf("PCIe x1 بالای چیپست", "بالاترین PCIe x16 متصل به CPU", "پایین‌ترین PCIe x4", "اسلات SATA"),
                correctIndex = 1,
                explanation = "اسلات PCIe x16 نزدیک‌تر به پردازنده معمولاً خطوط مستقیم از CPU دریافت می‌کند و حداکثر پهنای باند را برای کارت گرافیک فراهم می‌سازد."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("چرا دو برابر شدن نسل PCIe اهمیت دارد؟", "زیرا بدون نیاز به افزایش تعداد خطوط فیزیکی، سرعت انتقال داده را دو برابر می‌کند."),
                ReviewQuestion("اسلات M.2 برای نصب چه قطعه‌ای پرکاربرد است؟", "حافظه‌های SSD سریع با پروتکل NVMe (و در برخی مادربردها ماژول Wi-Fi).")
            )
        ),
        Lesson(
            id = "mb_io_ports",
            chapterNumber = 1,
            orderInChapter = 6,
            category = LessonCategory.MOTHERBOARD,
            titleFa = "درگاه‌های ورودی و خروجی",
            titleEn = "Input–Output Ports",
            difficulty = DifficultyLevel.BEGINNER,
            estimatedMinutes = 7,
            imageRes = R.drawable.img_motherboard_top,
            definition = "درگاه‌های ورودی و خروجی (I/O Ports) رابط‌های ارتباطی در پنل پشتی مادربرد (و هدرهای پنل جلویی) هستند که ارتباط کامپیوتر با تجهیزات بیرونی مانند نمایشگر، صفحه‌کلید، ماوس، شبکه و صدا را برقرار می‌کنند.",
            purposeAndBody = "پنل پشتی مادربرد شامل مجموعه‌ای از درگاه‌های استاندارد است که از طریق محافظ فلزی I/O Shield در پشت کیس در دسترس قرار می‌گیرند. در سیستم‌های دارای کارت گرافیک مجزا، کابل مانیتور باید به خروجی خود کارت گرافیک متصل شود نه درگاه HDMI/DP مادربرد!\n\nاز نظر داخلی نیز مادربرد هدرهایی برای USB جلوی کیس، دکمه پاور/ریست (Front Panel)، فن‌ها و درگاه‌های SATA دارد.",
            applications = listOf(
                "اتصال لوازم جانبی USB (ماوس، کیبورد، فلش، هارد اکسترنال)",
                "اتصال شبکه سیمی از طریق پورت RJ45 Ethernet",
                "خروجی صدا و ورودی میکروفون با جک‌های ۳.۵ میلی‌متری یا S/PDIF"
            ),
            technicalSpecs = listOf(
                "USB-A و USB-C با سرعت‌های USB 2.0 (480Mbps)، USB 3.2 (5–20Gbps)",
                "HDMI و DisplayPort روی مادربرد (فقط در صورت داشتن گرافیک مجتمع CPU فعال‌اند)",
                "پورت شبکه RJ45 با سرعت‌های رایج 1Gbps یا 2.5Gbps",
                "دکمه BIOS Flashback روی برخی بردها برای به‌روزرسانی بایوس بدون پردازنده"
            ),
            realExamples = listOf(
                "USB 3.2 Gen 2 Type-C (10 Gbps)",
                "HDMI 2.1 و DisplayPort 1.4",
                "Intel / Realtek 2.5GbE RJ45"
            ),
            commonMistakes = listOf(
                "متصل کردن کابل مانیتور به پورت HDMI مادربرد در حالی که کارت گرافیک مجزا نصب است (تصویر نمی‌دهد).",
                "اتصال دستگاه‌های پرسرعت مثل SSD اکسترنال به پورت سیاه‌رنگ USB 2.0 به‌جای پورت آبی/قرمز.",
                "جا گذاشتن I/O Shield هنگام بستن مادربرد داخل کیس."
            ),
            summary = "درگاه‌های I/O پل ارتباطی سیستم با دنیای بیرون هستند. هنگام وجود کارت گرافیک مجزا، نمایشگر را همیشه به خروجی کارت گرافیک وصل کنید.",
            exercise = LessonExercise(
                prompt = "اگر سیستمی دارای کارت گرافیک مجزا باشد اما کابل مانیتور به HDMI مادربرد وصل شود، چه رخ می‌دهد؟",
                options = listOf("کیفیت تصویر دو برابر می‌شود", "در بیشتر سیستم‌ها تصویری نمایش داده نمی‌شود", "رم سریع‌تر کار می‌کند", "سیستم وارد BIOS می‌شود"),
                correctIndex = 1,
                explanation = "با نصب کارت گرافیک مجزا، خروجی تصویر اصلی به GPU منتقل می‌شود و در بسیاری از پردازنده‌ها اصلاً گرافیک مجتمع وجود ندارد."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("رنگ آبی یا فیروزه‌ای در پورت‌های USB معمولاً نشانه چیست؟", "پشتیبانی از استاندارد USB 3.x با سرعت انتقال داده بسیار بیشتر از USB 2.0."),
                ReviewQuestion("پورت RJ45 چه کاربردی دارد؟", "اتصال سیمی کامپیوتر به شبکه محلی یا مودم (Ethernet).")
            )
        ),

        // ==================== CHAPTER 2: CPU ====================
        Lesson(
            id = "cpu_clock_speed",
            chapterNumber = 2,
            orderInChapter = 1,
            category = LessonCategory.CPU,
            titleFa = "فرکانس کاری",
            titleEn = "Clock Speed",
            difficulty = DifficultyLevel.BEGINNER,
            estimatedMinutes = 8,
            imageRes = R.drawable.img_cpu_chip,
            definition = "فرکانس کاری (Clock Speed) نشان می‌دهد پردازنده در هر ثانیه چند میلیارد چرخه پردازشی (Cycle) انجام می‌دهد و با واحد گیگاهرتز (GHz) اندازه‌گیری می‌شود.",
            purposeAndBody = "پردازنده‌های مدرن دو عدد فرکانس مهم دارند:\n• فرکانس پایه (Base Clock): سرعت پایدار در بار کاری معمولی و طولانی.\n• فرکانس بوست/توربو (Boost Clock): حداکثر سرعت لحظه‌ای در کارهای سبک یا تک‌هسته‌ای، مشروط به دمای مناسب و توان کافی.\n\nاشتباه بسیار رایج این است که فقط فرکانس بالاتر را مساوی عملکرد بهتر بدانیم! معیار مهم دیگری به نام IPC (تعداد دستورالعمل اجراشده در هر چرخه) وجود دارد. یک پردازنده نسل جدید با فرکانس 4.5GHz می‌تواند بسیار سریع‌تر از یک پردازنده قدیمی 5.0GHz باشد.",
            applications = listOf(
                "تأثیر مستقیم در واکنش‌پذیری سیستم و نرم‌افزارهای تک‌رشته‌ای",
                "بررسی نیاز به خنک‌کننده قوی‌تر برای حفظ فرکانس Boost",
                "درک تفاوت سرعت واقعی در مقایسه دو نسل متفاوت پردازنده"
            ),
            technicalSpecs = listOf(
                "1 GHz برابر است با یک میلیارد چرخه در هر ثانیه",
                "Base Clock: فرکانس پایدار تضمینی در شرایط استاندارد TDP",
                "Boost Clock: فرکانس اوج موقت هنگام وجود حاشیه حرارتی و توانی",
                "فرمول مفهومی عملکرد تک‌هسته ≈ Clock Speed × IPC"
            ),
            realExamples = listOf(
                "Core i5-13400: پایه 2.5GHz / بوست 4.6GHz",
                "Ryzen 7 7800X3D: پایه 4.2GHz / بوست 5.0GHz"
            ),
            commonMistakes = listOf(
                "مقایسه دو پردازنده از دو نسل یا معماری کاملاً متفاوت فقط بر اساس عدد GHz.",
                "نادیده گرفتن کاهش فرکانس خودکار (Thermal Throttling) هنگام داغ شدن CPU.",
                "گمان اینکه پردازنده همیشه روی حداکثر فرکانس Boost باقی می‌ماند."
            ),
            summary = "فرکانس کاری سرعت چرخه پردازنده را بر حسب GHz بیان می‌کند، اما برای قضاوت دقیق باید آن را در کنار IPC، نسل معماری و تعداد هسته‌ها بررسی کرد.",
            comparisonTable = ComparisonTable(
                title = "تفاوت فرکانس پایه و بوست",
                headers = listOf("ویژگی", "Base Clock", "Boost Clock"),
                rows = listOf(
                    ComparisonRow("پایداری", listOf("همیشگی در بار کامل", "موقت و وابسته به دما")),
                    ComparisonRow("مصرف انرژی", listOf("نزدیک به TDP", "ممکن است بالاتر رود")),
                    ComparisonRow("کاربرد", listOf("رندر طولانی", "بارهای کوتاه/بازی"))
                )
            ),
            exercise = LessonExercise(
                prompt = "چرا ممکن است پردازنده‌ای با فرکانس 4.4GHz از یک پردازنده قدیمی‌تر 4.8GHz سریع‌تر باشد؟",
                options = listOf("به‌دلیل رنگ برد", "به‌دلیل IPC بالاتر در معماری جدید", "به‌دلیل وزن بیشتر", "فرکانس کمتر همیشه بهتر است"),
                correctIndex = 1,
                explanation = "معماری جدیدتر در هر چرخه ساعت دستورالعمل‌های بیشتری اجرا می‌کند (IPC بالاتر)، بنابراین با فرکانس کمتر هم خروجی بالاتری دارد."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("تفاوت Base Clock و Boost Clock چیست؟", "Base فرکانس پایدار در بار عادی است و Boost حداکثر فرکانس در شرایط دمایی و توانی مساعد است."),
                ReviewQuestion("مخفف IPC به چه معناست؟", "Instructions Per Cycle یا تعداد دستورالعمل اجراشده در هر چرخه ساعت.")
            )
        ),
        Lesson(
            id = "cpu_cores",
            chapterNumber = 2,
            orderInChapter = 2,
            category = LessonCategory.CPU,
            titleFa = "تعداد هسته‌ها",
            titleEn = "CPU Cores",
            difficulty = DifficultyLevel.BEGINNER,
            estimatedMinutes = 9,
            imageRes = R.drawable.img_cpu_chip,
            definition = "هسته پردازشی (Core) یک واحد مستقل اجرا در داخل تراشه CPU است که می‌تواند دستورالعمل‌های یک برنامه را به‌صورت واقعی و هم‌زمان پردازش کند.",
            purposeAndBody = "هرچه تعداد هسته‌ها بیشتر باشد، پردازنده توان بیشتری برای انجام هم‌زمان کارهای سنگین (Multitasking، رندر سه‌بعدی، تدوین ویدئو و کامپایل کد) دارد.\n\nتفاوت هسته (Core) و رشته (Thread): فناوری‌هایی مانند Hyper-Threading (اینتل) یا SMT (AMD) اجازه می‌دهند هر هسته فیزیکی دو رشته منطقی اجرا کند. البته دو رشته منطقی معادل دو هسته فیزیکی مستقل نیستند، اما کارایی را در کارهای چندرشته‌ای بهبود می‌بخشند.\n\nدر معماری‌های هیبریدی جدید اینتل دو نوع هسته وجود دارد: P-Core (قدرتمند برای کارهای اصلی) و E-Core (کم‌مصرف برای کارهای پس‌زمینه).",
            applications = listOf(
                "اجرای هم‌زمان چندین برنامه بدون افت محسوس سرعت",
                "تسریع رندر ویدئو، ماشین‌های مجازی و محاسبات علمی",
                "توزیع بار کاری بین هسته‌های پرقدرت و کم‌مصرف"
            ),
            technicalSpecs = listOf(
                "۴ هسته: مناسب کارهای اداری، آموزشی و روزمره",
                "۶ تا ۸ هسته: استاندارد بازی و نرم‌افزارهای نیمه‌حرفه‌ای",
                "۱۲ هسته و بیشتر: مناسب ایستگاه کاری، رندر و تولید محتوای حرفه‌ای",
                "SMT / Hyper-Threading: اجرای هم‌زمان ۲ Thread روی هر Core فیزیکی"
            ),
            realExamples = listOf(
                "Ryzen 5 7600: 6 Cores / 12 Threads",
                "Core i7-13700K: 16 Cores (8P + 8E) / 24 Threads"
            ),
            commonMistakes = listOf(
                "اشتباه گرفتن تعداد Threadهای منطقی با تعداد Coreهای فیزیکی.",
                "تصور اینکه برنامه تک‌رشته‌ای با خرید پردازنده ۱۶ هسته‌ای خودکار ۴ برابر سریع‌تر می‌شود.",
                "بی‌توجهی به اینکه هسته‌های E-Core سرعت کمتری از P-Core دارند."
            ),
            summary = "هسته‌ها واحدهای واقعی پردازش هم‌زمان هستند و رشته‌ها مسیرهای منطقی اجرا روی آن‌ها. تعداد هسته بیشتر برای کارهای چندوظیفه‌ای و سنگین اهمیت بالایی دارد.",
            comparisonTable = ComparisonTable(
                title = "مقایسه هسته فیزیکی و رشته منطقی",
                headers = listOf("مفهوم", "Core (هسته)", "Thread (رشته)"),
                rows = listOf(
                    ComparisonRow("ماهیت", listOf("سخت‌افزار فیزیکی مستقل", "مسیر منطقی اجرا")),
                    ComparisonRow("تأثیر کارایی", listOf("بیشترین افزایش توان", "بهبود ۲۰–۳۰٪ چندرشته‌ای")),
                    ComparisonRow("مثال", listOf("۶ هسته", "۱۲ رشته با SMT"))
                )
            ),
            exercise = LessonExercise(
                prompt = "پردازنده‌ای با ۸ هسته فیزیکی و فناوری SMT معمولاً چند رشته (Thread) در سیستم‌عامل نمایش می‌دهد؟",
                options = listOf("۴ رشته", "۸ رشته", "۱۶ رشته", "۳۲ رشته"),
                correctIndex = 2,
                explanation = "با فناوری SMT یا Hyper-Threading هر هسته فیزیکی می‌تواند دو رشته منطقی ارائه دهد؛ بنابراین ۸×۲ = ۱۶ رشته."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("در چه نوع کارهایی تعداد هسته بیشتر اهمیت بالاتری دارد؟", "رندر سه‌بعدی، تدوین ویدئو، ماشین‌های مجازی و اجرای هم‌زمان چند برنامه سنگین."),
                ReviewQuestion("تفاوت P-Core و E-Core در پردازنده‌های هیبریدی چیست؟", "P-Core هسته پرقدرت برای کارهای اصلی و E-Core هسته کم‌مصرف برای کارهای پس‌زمینه و چندرشته‌ای است.")
            )
        ),
        Lesson(
            id = "cpu_cache",
            chapterNumber = 2,
            orderInChapter = 3,
            category = LessonCategory.CPU,
            titleFa = "حافظه نهان",
            titleEn = "Cache Memory",
            difficulty = DifficultyLevel.INTERMEDIATE,
            estimatedMinutes = 9,
            imageRes = R.drawable.img_cpu_chip,
            definition = "حافظه نهان (Cache) حافظه‌ای فوق‌العاده سریع از نوع SRAM است که دقیقاً درون تراشه پردازنده قرار دارد تا داده‌ها و دستورالعمل‌های پرمصرف را نزدیک هسته‌ها نگه دارد.",
            purposeAndBody = "حتی سریع‌ترین رم‌های DDR5 نسبت به سرعت هسته پردازنده بسیار کند محسوب می‌شوند. حافظه نهان این فاصله سرعت (Bottleneck) را پر می‌کند. اگر داده مورد نیاز در Cache پیدا شود، به آن Cache Hit گفته می‌شود و پردازنده بدون انتظار کار را ادامه می‌دهد.\n\nسلسله‌مراتب کش:\n• L1 Cache: کوچک‌ترین و سریع‌ترین سطح، اختصاصی برای هر هسته.\n• L2 Cache: بزرگ‌تر از L1 و کمی کندتر، معمولاً اختصاصی برای هر هسته.\n• L3 Cache: بزرگ‌ترین سطح (ده‌ها مگابایت)، مشترک بین همه هسته‌ها.",
            applications = listOf(
                "کاهش شدید تأخیر دسترسی به داده‌های تکراری",
                "افزایش چشمگیر کارایی در بازی‌ها، کامپایلرها و پایگاه‌داده‌ها",
                "کاهش ترافیک و وابستگی دائمی به حافظه رم اصلی"
            ),
            technicalSpecs = listOf(
                "L1: حدود 64–128KB به‌ازای هر هسته با تأخیر ~1 نانوثانیه",
                "L2: حدود 512KB–2MB به‌ازای هر هسته با تأخیر ~4–12 نانوثانیه",
                "L3: حدود 16MB–96MB مشترک بین هسته‌ها با تأخیر ~15–40 نانوثانیه",
                "ساخته شده از حافظه استاتیک (SRAM) بدون نیاز به Refresh مداوم"
            ),
            realExamples = listOf(
                "AMD Ryzen 7 7800X3D با 96MB L3 Cache (3D V-Cache)",
                "Intel Core i5-13600K با 24MB L3 و 20MB L2 Cache"
            ),
            commonMistakes = listOf(
                "یکسان دانستن حافظه Cache با RAM یا SSD.",
                "تصور اینکه حافظه Cache قابل ارتقا یا تعویض توسط کاربر است.",
                "نادیده گرفتن نقش کلیدی اندازه کش در سرعت اجرای بازی‌ها."
            ),
            summary = "کش سلسله‌مراتبی از حافظه‌های فوق‌سریع SRAM داخل پردازنده است که در سه سطح L1، L2 و L3 فاصله سرعت بین CPU و RAM را کاهش می‌دهد.",
            comparisonTable = ComparisonTable(
                title = "مقایسه سطوح حافظه نهان (L1 / L2 / L3)",
                headers = listOf("سطح", "ظرفیت تقریبی", "سرعت / تأخیر", "اشتراک"),
                rows = listOf(
                    ComparisonRow("L1", listOf("چند ده KB", "سریع‌ترین", "اختصاصی هسته")),
                    ComparisonRow("L2", listOf("چند صد KB تا 2MB", "بسیار سریع", "معمولاً اختصاصی")),
                    ComparisonRow("L3", listOf("16MB تا 96MB+", "سریع", "مشترک کل هسته‌ها"))
                )
            ),
            exercise = LessonExercise(
                prompt = "کدام سطح از حافظه نهان پردازنده دارای کمترین ظرفیت اما بالاترین سرعت است؟",
                options = listOf("RAM", "L3 Cache", "L2 Cache", "L1 Cache"),
                correctIndex = 3,
                explanation = "L1 Cache نزدیک‌ترین سطح به واحدهای محاسباتی هسته است و کوچک‌ترین ظرفیت و سریع‌ترین زمان دسترسی را دارد."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("اگر داده مورد نیاز پردازنده در Cache موجود باشد چه نامیده می‌شود؟", "Cache Hit (اصابت کش)."),
                ReviewQuestion("چرا L3 Cache را از نوع SRAM می‌سازند و نه DRAM؟", "چون SRAM سرعت بسیار بالاتری دارد و نیاز به تازه‌سازی مداوم بار خازنی ندارد.")
            )
        ),
        Lesson(
            id = "cpu_power",
            chapterNumber = 2,
            orderInChapter = 4,
            category = LessonCategory.CPU,
            titleFa = "مصرف انرژی",
            titleEn = "Power Consumption",
            difficulty = DifficultyLevel.INTERMEDIATE,
            estimatedMinutes = 8,
            imageRes = R.drawable.img_pc_internals,
            definition = "مصرف انرژی پردازنده میزان توان الکتریکی (بر حسب وات، W) است که CPU در حالت بیکاری، بار عادی و بار حداکثری مصرف کرده و به حرارت تبدیل می‌کند.",
            purposeAndBody = "مهم‌ترین شاخص حرارتی، TDP (توان طراحی حرارتی) است که نشان می‌دهد خنک‌کننده چقدر گرما باید دفع کند. با این حال، در پردازنده‌های مدرن توان واقعی لحظه‌ای در حالت Boost (مانند PL2 در اینتل یا PPT در AMD) می‌تواند بسیار بیشتر از TDP پایه باشد!\n\nاگر خنک‌کننده نتواند گرما را دفع کند، پردازنده برای محافظت از خود فرکانس را کاهش می‌دهد که به آن Thermal Throttling گفته می‌شود.",
            applications = listOf(
                "انتخاب خنک‌کننده بادی یا مایع متناسب با توان واقعی پردازنده",
                "محاسبه ظرفیت مناسب منبع تغذیه (PSU) کل سیستم",
                "تنظیم تهویه مناسب کیس و بررسی دمای ایمن کاری"
            ),
            technicalSpecs = listOf(
                "TDP پایه: معمولاً 65W در مدل‌های میان‌رده و 125W+ در پرچم‌داران",
                "حداکثر توان توربو ممکن است به 180W تا 253W برسد",
                "Thermal Throttling: کاهش خودکار فرکانس حوالی دمای ۹۵ تا ۱۰۰ درجه سانتی‌گراد",
                "استفاده از خمیر حرارتی (Thermal Paste) برای پر کردن شکاف میکروسکوپی بین CPU و کولر"
            ),
            realExamples = listOf(
                "Ryzen 5 7600: TDP 65W (قابل خنک‌کاری با کولر ساده)",
                "Core i9-13900K: TDP 125W / حداکثر توان توربو تا 253W"
            ),
            commonMistakes = listOf(
                "فراموش کردن کندن برچسب پلاستیکی کف هیت‌سینک خنک‌کننده پیش از نصب.",
                "استفاده از کولر ضعیف استوک برای پردازنده‌های پرمصرف سری K/X.",
                "تساوی فرض کردن دقیق TDP با حداکثر مصرف برق لحظه‌ای از پریز."
            ),
            summary = "توان مصرفی و حرارت پردازنده تعیین‌کننده نوع خنک‌کننده و ظرفیت پاور است؛ خنک‌کاری ناکافی باعث افت عملکرد (Thermal Throttling) می‌شود.",
            comparisonTable = ComparisonTable(
                title = "راهنمای انتخاب خنک‌کننده بر اساس توان مصرفی",
                headers = listOf("رده توان", "مثال پردازنده", "خنک‌کننده پیشنهادی"),
                rows = listOf(
                    ComparisonRow("تا 65W", listOf("مدل‌های پایه", "ایرکولر ساده / استوک")),
                    ComparisonRow("65–150W", listOf("میان‌رده قوی", "ایرکولر برجی ۴–۶ لوله")),
                    ComparisonRow("150W+", listOf("پرچم‌دار", "برجی دوتایی یا واترکولر"))
                )
            ),
            exercise = LessonExercise(
                prompt = "وقتی دمای پردازنده از حد مجاز فراتر می‌رود، پدیده Thermal Throttling چه عملی انجام می‌دهد؟",
                options = listOf("فرکانس را افزایش می‌دهد", "برای جلوگیری از آسیب، فرکانس و ولتاژ را کاهش می‌دهد", "رم را خاموش می‌کند", "سرعت فن را صفر می‌کند"),
                correctIndex = 1,
                explanation = "Thermal Throttling مکانیزم حفاظتی پردازنده است که با کم کردن سرعت و ولتاژ، تولید گرما را مهار می‌کند."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("خمیر حرارتی (Thermal Paste) چه نقشی دارد؟", "حفره‌های هوایی میکروسکوپی بین سطح پردازنده و پایه خنک‌کننده را پر کرده و انتقال گرما را بسیار بهتر می‌کند."),
                ReviewQuestion("آیا مقدار TDP همیشه برابر حداکثر مصرف برق CPU است؟", "خیر، در حالت Boost توان لحظه‌ای می‌تواند بیشتر از TDP اعلام‌شده باشد.")
            )
        ),
        Lesson(
            id = "cpu_compatibility",
            chapterNumber = 2,
            orderInChapter = 5,
            category = LessonCategory.CPU,
            titleFa = "سازگاری پردازنده",
            titleEn = "CPU Compatibility",
            difficulty = DifficultyLevel.ADVANCED,
            estimatedMinutes = 10,
            imageRes = R.drawable.img_pc_internals,
            definition = "سازگاری پردازنده (CPU Compatibility) به معنای هم‌خوانی کامل فیزیکی، الکتریکی و نرم‌افزاری (BIOS) میان پردازنده با مادربرد، حافظه رم، خنک‌کننده و منبع تغذیه است.",
            purposeAndBody = "صرفِ یکسان بودن سوکت به‌تنهایی تضمین نمی‌کند که پردازنده روی مادربرد روشن شود! پیش از خرید یا مونتاژ باید ۵ شرط طلایی سازگاری بررسی شود:\n۱. هم‌خوانی سوکت (Socket): مثل LGA 1700 یا AM5.\n۲. پشتیبانی چیپست (Chipset) از آن نسل.\n۳. نسخه بایوس (BIOS): مادربردهای قدیمی‌تر ممکن است برای پردازنده جدیدتر نیاز به آپدیت بایوس داشته باشند.\n۴. سازگاری نسل رم (DDR4 یا DDR5).\n۵. توان مدار VRM مادربرد و براکت نصب خنک‌کننده.",
            applications = listOf(
                "جلوگیری از خرید قطعات ناسازگار در زمان اسمبل یا ارتقا",
                "بررسی لیست پشتیبانی رسمی پردازنده (CPU Support List) پیش از تعویض CPU",
                "تشخیص علت روشن نشدن سیستم پس از ارتقای پردازنده"
            ),
            technicalSpecs = listOf(
                "پشتیبانی بایوس: بسیار مهم هنگام نصب نسل‌های جدید روی مادربردهای قدیمی‌تر هم‌سوکت",
                "مدار تغذیه VRM: پردازنده پرمصرف روی برد اقتصادی دچار افت فرکانس می‌شود",
                "نوع براکت کولر: سوکت LGA 1700 و AM5 به براکت مخصوص خود نیاز دارند",
                "منبع تغذیه (PSU): وجود کانکتور ۸ پین EPS و توان کل کافی"
            ),
            realExamples = listOf(
                "Core i5-13600K + مادربرد Z790 LGA1700 + رم DDR5",
                "Ryzen 5 5600 + مادربرد B550 AM4 + رم DDR4 (در برخی بردها نیازمند آپدیت بایوس)"
            ),
            commonMistakes = listOf(
                "تصور اینکه هر پردازنده‌ای با همان برند (مثلاً اینتل) روی هر مادربرد اینتلی نصب می‌شود.",
                "فراموش کردن به‌روزرسانی BIOS پیش از تعویض پردازنده قدیمی با نسل جدید هم‌سوکت.",
                "ترکیب پردازنده پرچم‌دار با مادربرد اقتصادی دارای VRM ضعیف."
            ),
            summary = "سازگاری پردازنده نیازمند بررسی پنج عامل است: سوکت، چیپست، نسخه BIOS، نسل حافظه رم و توان تغذیه/خنک‌کاری.",
            comparisonTable = ComparisonTable(
                title = "چک‌لیست ۵ گانه سازگاری پردازنده",
                headers = listOf("مورد بررسی", "وضعیت صحیح", "خطر عدم سازگاری"),
                rows = listOf(
                    ComparisonRow("سوکت", listOf("کاملاً همسان", "عدم نصب فیزیکی / آسیب پین")),
                    ComparisonRow("چیپست", listOf("پشتیبانی نسل CPU", "روشن نشدن یا افت امکانات")),
                    ComparisonRow("BIOS", listOf("نسخه منطبق با CPU", "تصویر ندادن سیستم (No POST)")),
                    ComparisonRow("رم / VRM", listOf("نسل همسان و تغذیه کافی", "ناپایداری یا افت فرکانس"))
                )
            ),
            exercise = LessonExercise(
                prompt = "پردازنده جدیدی را روی مادربرد هم‌سوکت قدیمی‌تر نصب کرده‌اید اما سیستم تصویر نمی‌دهد؛ محتمل‌ترین دلیل چیست؟",
                options = listOf("فرکانس مانیتور بالا است", "نیاز به به‌روزرسانی BIOS مادربرد", "رنگ کابل برق", "اندازه کیس"),
                correctIndex = 1,
                explanation = "حتی با سوکت یکسان، اگر بایوس مادربرد قدیمی‌تر از تاریخ عرضه پردازنده باشد، آن را شناسایی نمی‌کند و نیاز به آپدیت BIOS دارد."
            ),
            reviewQuestions = listOf(
                ReviewQuestion("چرا هم‌خوانی سوکت به‌تنهایی برای سازگاری کافی نیست؟", "زیرا چیپست، نسخه BIOS، نوع رم و توان VRM نیز باید با پردازنده هم‌خوانی داشته باشند."),
                ReviewQuestion("در هنگام نصب پردازنده پرمصرف روی مادربرد با VRM ضعیف چه اتفاقی می‌افتد؟", "مدار تغذیه بیش از حد داغ شده و باعث کاهش فرکانس پردازنده و ناپایداری سیستم می‌شود.")
            )
        )
    )

    fun getLessonById(id: String): Lesson? = lessons.find { it.id == id }
    fun getLessonsByChapter(chapterNumber: Int): List<Lesson> =
        lessons.filter { it.chapterNumber == chapterNumber }.sortedBy { it.orderInChapter }
}
