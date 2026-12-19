package com.example.data.content

import com.example.R
import com.example.data.model.AchievementDef
import com.example.data.model.AssemblyOption
import com.example.data.model.AssemblySlot
import com.example.data.model.DifficultyLevel
import com.example.data.model.HardwareErrorCase
import com.example.data.model.HardwareErrorItem
import com.example.data.model.LabComponent3D
import com.example.data.model.MediaGuide
import com.example.data.model.MediaGuideStep
import com.example.data.model.MotherboardHotspot
import com.example.data.model.TroubleshootingScenario

object LabsAndGamesContent {

    val labComponents3D: List<LabComponent3D> = listOf(
        LabComponent3D(
            id = "case",
            nameFa = "کیس کامپیوتر",
            nameEn = "Computer Case",
            shortRole = "اسکلت محافظ و مسیر جریان هوای سیستم",
            detailedExplanation = "کیس (شاسی) تمام قطعات را به‌صورت ایمن در جای خود نگه می‌دارد، از ورود گردوغبار و ضربه جلوگیری می‌کند و با ایجاد جریان هوای ورودی و خروجی (Airflow)، دمای سیستم را متعادل نگه می‌دارد.",
            specsSummary = "سازگار با ATX / Micro-ATX • پنل شیشه‌ای بازشو",
            connectedTo = listOf("motherboard", "psu", "cooling"),
            relatedLessonId = "mb_form_factor",
            cx = 0f, cy = 0f, cz = 0f, w = 1.9f, h = 1.95f, d = 1.05f,
            ex = 0f, ey = 0f, ez = -0.35f,
            colorHex = 0xFF282B42
        ),
        LabComponent3D(
            id = "motherboard",
            nameFa = "مادربرد",
            nameEn = "Motherboard",
            shortRole = "برد اصلی اتصال و هماهنگی تمام قطعات",
            detailedExplanation = "مادربرد میزبان سوکت پردازنده، بانک‌های حافظه رم، چیپست، شکاف‌های PCIe، اسلات‌های M.2 و درگاه‌های ورودی/خروجی است و تغذیه و مسیرهای داده را میان همه بخش‌ها مدیریت می‌کند.",
            specsSummary = "ATX (305×244mm) • 4×DIMM • PCIe x16",
            connectedTo = listOf("cpu", "ram", "gpu", "storage", "psu", "expansion"),
            relatedLessonId = "mb_form_factor",
            cx = -0.05f, cy = 0.08f, cz = -0.34f, w = 1.38f, h = 1.42f, d = 0.08f,
            ex = -0.08f, ey = 0f, ez = -0.58f,
            colorHex = 0xFF1F243D
        ),
        LabComponent3D(
            id = "cpu",
            nameFa = "پردازنده",
            nameEn = "CPU",
            shortRole = "مغز محاسباتی و کنترل‌کننده سیستم",
            detailedExplanation = "پردازنده مرکزی (CPU) دستورالعمل‌های سیستم‌عامل و برنامه‌ها را اجرا می‌کند. کارایی آن به فرکانس کاری، IPC، تعداد هسته‌ها/رشته‌ها و حافظه نهان (L1/L2/L3) وابسته است.",
            specsSummary = "LGA Socket • 6–16 Cores • L1/L2/L3 Cache",
            connectedTo = listOf("motherboard", "cooling", "ram"),
            relatedLessonId = "cpu_cores",
            cx = -0.15f, cy = 0.34f, cz = -0.22f, w = 0.36f, h = 0.36f, d = 0.08f,
            ex = -0.22f, ey = 0.25f, ez = 0.15f,
            colorHex = 0xFFA855F7
        ),
        LabComponent3D(
            id = "cooling",
            nameFa = "سیستم خنک‌کننده",
            nameEn = "Cooling System",
            shortRole = "دفع حرارت پردازنده و جلوگیری از Throttling",
            detailedExplanation = "خنک‌کننده بادی (هیت‌سینک + لوله‌های مسی + فن) یا مایع گرمای سطح پردازنده را از طریق خمیر حرارتی جذب و به جریان هوای کیس منتقل می‌کند تا فرکانس Boost پایدار بماند.",
            specsSummary = "Tower Cooler • 120mm PWM Fan • 4–6 Heatpipes",
            connectedTo = listOf("cpu", "case"),
            relatedLessonId = "cpu_power",
            cx = -0.15f, cy = 0.34f, cz = 0.06f, w = 0.42f, h = 0.46f, d = 0.34f,
            ex = -0.30f, ey = 0.48f, ez = 0.65f,
            colorHex = 0xFF7C3AED
        ),
        LabComponent3D(
            id = "ram",
            nameFa = "حافظه رم",
            nameEn = "RAM (DIMM)",
            shortRole = "حافظه موقت فوق‌سریع برنامه‌های در حال اجرا",
            detailedExplanation = "ماژول‌های رم داده‌های فعال سیستم‌عامل و نرم‌افزارها را برای دسترسی سریع پردازنده نگه می‌دارند. نصب ۲ ماژول در اسلات‌های A2 و B2 حالت دوکاناله (Dual-Channel) را فعال می‌کند.",
            specsSummary = "DDR4 / DDR5 • 288-Pin • Dual-Channel",
            connectedTo = listOf("motherboard", "cpu"),
            relatedLessonId = "mb_dimm_socket",
            cx = 0.32f, cy = 0.34f, cz = -0.16f, w = 0.16f, h = 0.56f, d = 0.22f,
            ex = 0.46f, ey = 0.28f, ez = 0.38f,
            colorHex = 0xFF22D3EE
        ),
        LabComponent3D(
            id = "gpu",
            nameFa = "کارت گرافیک",
            nameEn = "GPU",
            shortRole = "پردازش تصویر، رندر سه‌بعدی و خروجی نمایشگر",
            detailedExplanation = "کارت گرافیک در بالاترین اسلات PCIe x16 نصب می‌شود و وظیفه محاسبات موازی گرافیکی و ارسال تصویر باکیفیت به مانیتور از طریق HDMI/DisplayPort را دارد.",
            specsSummary = "PCIe 4.0 x16 • HDMI / DP • تغذیه مجزا",
            connectedTo = listOf("motherboard", "psu"),
            relatedLessonId = "mb_expansion_slots",
            cx = -0.05f, cy = -0.10f, cz = -0.04f, w = 1.05f, h = 0.19f, d = 0.42f,
            ex = -0.12f, ey = -0.18f, ez = 0.62f,
            colorHex = 0xFF3B82F6
        ),
        LabComponent3D(
            id = "storage",
            nameFa = "حافظه ذخیره‌سازی",
            nameEn = "SSD / NVMe",
            shortRole = "نگهداری دائمی سیستم‌عامل، فایل‌ها و برنامه‌ها",
            detailedExplanation = "درایوهای SSD NVMe در اسلات M.2 روی مادربرد نصب می‌شوند و سرعت خواندن/نوشتن چندین برابر بیشتر از هارددیسک‌های سنتی HDD (مبتنی بر کابل SATA) دارند.",
            specsSummary = "M.2 NVMe PCIe 4.0 • یا SATA III 6Gb/s",
            connectedTo = listOf("motherboard", "psu"),
            relatedLessonId = "mb_expansion_slots",
            cx = 0.08f, cy = -0.34f, cz = -0.22f, w = 0.48f, h = 0.13f, d = 0.07f,
            ex = 0.45f, ey = -0.32f, ez = 0.25f,
            colorHex = 0xFF10B981
        ),
        LabComponent3D(
            id = "expansion",
            nameFa = "کارت توسعه جانبی",
            nameEn = "Expansion Card",
            shortRole = "افزودن قابلیت شبکه بی‌سیم، صدا یا کپچر",
            detailedExplanation = "کارت‌های توسعه کوچک‌تر در شکاف‌های PCIe x1 یا x4 نصب می‌شوند و امکان افزودن امکاناتی مانند Wi-Fi 6، درگاه USB اضافی یا کارت صدای حرفه‌ای را فراهم می‌کنند.",
            specsSummary = "PCIe x1 / x4 • Add-in Card",
            connectedTo = listOf("motherboard"),
            relatedLessonId = "mb_expansion_slots",
            cx = -0.18f, cy = -0.44f, cz = -0.10f, w = 0.56f, h = 0.11f, d = 0.26f,
            ex = -0.45f, ey = -0.52f, ez = 0.40f,
            colorHex = 0xFFF59E0B
        ),
        LabComponent3D(
            id = "psu",
            nameFa = "منبع تغذیه",
            nameEn = "Power Supply (PSU)",
            shortRole = "تبدیل برق شهری AC به ولتاژهای پایدار DC",
            detailedExplanation = "پاور برق 220V را به ولتاژهای دقیق 12V، 5V و 3.3V تبدیل می‌کند و از طریق کابل‌های 24-pin ATX، 8-pin EPS و PCIe همه قطعات را تغذیه می‌نماید.",
            specsSummary = "650W–850W • 80+ Gold • 24-Pin / EPS / PCIe",
            connectedTo = listOf("motherboard", "gpu", "storage"),
            relatedLessonId = "cpu_power",
            cx = -0.38f, cy = -0.74f, cz = -0.05f, w = 0.72f, h = 0.36f, d = 0.56f,
            ex = -0.62f, ey = -0.92f, ez = 0.22f,
            colorHex = 0xFF475569
        )
    )

    val assemblyCatalog: List<AssemblyOption> = listOf(
        // Motherboards
        AssemblyOption("mb_b760", AssemblySlot.MOTHERBOARD, "مادربرد ASUS B760M (DDR5)", "ASUS B760M-A", "LGA1700 • mATX • DDR5", socket = "LGA1700", formFactor = "Micro-ATX", ramType = "DDR5", description = "مناسب پردازنده‌های نسل ۱۳ و ۱۴ اینتل با حافظه DDR5."),
        AssemblyOption("mb_z790", AssemblySlot.MOTHERBOARD, "مادربرد MSI Z790 (DDR4)", "MSI PRO Z790-A", "LGA1700 • ATX • DDR4", socket = "LGA1700", formFactor = "ATX", ramType = "DDR4", description = "مادربرد کامل ATX برای سوکت LGA1700 با پشتیبانی از DDR4."),
        AssemblyOption("mb_b650", AssemblySlot.MOTHERBOARD, "مادربرد Gigabyte B650 (DDR5)", "B650 Gaming X", "AM5 • ATX • DDR5", socket = "AM5", formFactor = "ATX", ramType = "DDR5", description = "پلتفرم مدرن AM5 برای پردازنده‌های Ryzen 7000 به بعد."),
        // CPUs
        AssemblyOption("cpu_i5", AssemblySlot.CPU, "پردازنده Intel Core i5-13400", "i5-13400", "LGA1700 • 10C • 65W", socket = "LGA1700", wattage = 148, description = "پردازنده میان‌رده متعادل با سوکت LGA 1700."),
        AssemblyOption("cpu_r5", AssemblySlot.CPU, "پردازنده AMD Ryzen 5 7600", "Ryzen 5 7600", "AM5 • 6C/12T • 65W", socket = "AM5", wattage = 88, description = "پردازنده پرسرعت ۶ هسته‌ای ویژه سوکت AM5."),
        AssemblyOption("cpu_i7", AssemblySlot.CPU, "پردازنده Intel Core i7-13700K", "i7-13700K", "LGA1700 • 16C • 125W+", socket = "LGA1700", wattage = 253, description = "پردازنده پرچم‌دار پرمصرف نیازمند کولر و پاور قوی."),
        // RAM
        AssemblyOption("ram_ddr5", AssemblySlot.RAM, "رم دوکاناله 32GB DDR5-6000", "2×16GB DDR5", "DDR5 • Dual-Channel", ramType = "DDR5", description = "حافظه پرسرعت نسل جدید ویژه مادربردهای DDR5."),
        AssemblyOption("ram_ddr4", AssemblySlot.RAM, "رم دوکاناله 16GB DDR4-3200", "2×8GB DDR4", "DDR4 • Dual-Channel", ramType = "DDR4", description = "حافظه اقتصادی و پایدار ویژه مادربردهای DDR4."),
        // Coolers
        AssemblyOption("cool_air", AssemblySlot.COOLER, "خنک‌کننده برجی ۴ لوله حرارتی", "Tower Air Cooler", "تا 180W TDP", wattage = 180, description = "مناسب اکثر پردازنده‌های اقتصادی و میان‌رده."),
        AssemblyOption("cool_aio", AssemblySlot.COOLER, "واترکولر ۲۴۰ میلی‌متری AIO", "AIO 240mm", "تا 280W TDP", wattage = 280, description = "مناسب پردازنده‌های قدرتمند و پرمصرف مانند سری K."),
        // Storage
        AssemblyOption("st_nvme", AssemblySlot.STORAGE, "اس‌اس‌دی 1TB M.2 NVMe", "NVMe Gen4", "PCIe 4.0 x4", description = "نصب مستقیم در اسلات M.2 با سرعت بسیار بالا."),
        AssemblyOption("st_sata", AssemblySlot.STORAGE, "اس‌اس‌دی 512GB SATA III", "2.5\" SATA SSD", "کابل SATA + برق", description = "نیازمند اتصال کابل دیتا و برق SATA به مادربرد و پاور."),
        // GPUs
        AssemblyOption("gpu_mid", AssemblySlot.GPU, "کارت گرافیک RTX 4060", "PCIe x16", "توصیه پاور ≥ 550W", wattage = 115, description = "مصرف بهینه و مناسب سیستم‌های میان‌رده."),
        AssemblyOption("gpu_high", AssemblySlot.GPU, "کارت گرافیک RTX 4070 Ti", "PCIe x16", "توصیه پاور ≥ 750W", wattage = 285, description = "کارت قدرتمند نیازمند پاور با ظرفیت بالا."),
        // PSUs
        AssemblyOption("psu_550", AssemblySlot.PSU, "منبع تغذیه 550W 80+ Bronze", "550W PSU", "توان 550 وات", wattage = 550, description = "مناسب سیستم‌های میان‌رده با مصرف متعادل."),
        AssemblyOption("psu_750", AssemblySlot.PSU, "منبع تغذیه 750W 80+ Gold", "750W PSU", "توان 750 وات", wattage = 750, description = "مناسب سیستم‌های حرفه‌ای با کارت گرافیک پرمصرف.")
    )

    val troubleshootingScenarios: List<TroubleshootingScenario> = listOf(
        TroubleshootingScenario(
            id = "ts_no_display_ram",
            title = "روشن شدن سیستم بدون تصویر و بوق مداوم",
            difficulty = DifficultyLevel.BEGINNER,
            symptom = "فن‌های کیس و پردازنده می‌چرخند اما هیچ تصویری روی مانیتور نمایش داده نمی‌شود و LED نارنجی DRAM روی مادربرد روشن می‌ماند.",
            indicators = listOf("DRAM LED: روشن", "فن‌ها: فعال", "تصویر: ندارد"),
            clues = listOf(
                "دانش‌آموز دیروز دو ماژول رم را برای تمیزکاری خارج کرده است.",
                "گیره یکی از اسلات‌های رم کمی بالاتر از دیگری قرار دارد.",
                "رم‌ها در شکاف‌های A1 و A2 نصب شده‌اند."
            ),
            options = listOf(
                "تعویض کامل منبع تغذیه (PSU)",
                "خاموش کردن سیستم، جا زدن کامل رم‌ها تا شنیدن صدای قفل و قرار دادن در A2 و B2",
                "آپدیت کردن سیستم‌عامل روی فلش",
                "تعویض کابل شبکه RJ45"
            ),
            correctOptionIndex = 1,
            technicalReason = "روشن ماندن چراغ DRAM نشان‌دهنده خطای شناسایی حافظه رم است. نشستن ناقص رم یا چیدمان اشتباه باعث توقف فرآیند POST می‌شود.",
            preventionTip = "همیشه رم را با فشار عمودی یکنواخت جا بزنید تا گیره‌های دو سر اسلات به‌طور کامل قفل شوند."
        ),
        TroubleshootingScenario(
            id = "ts_cpu_mismatch",
            title = "عدم نصب پردازنده جدید روی مادربرد قدیمی",
            difficulty = DifficultyLevel.BEGINNER,
            symptom = "هنگام تعویض پردازنده، CPU در سوکت مادربرد جا نمی‌گیرد و فاصله لبه‌ها هم‌خوانی ندارد.",
            indicators = listOf("سوکت برد: AM4 (PGA)", "پردازنده: Intel Core i5 (LGA 1700)"),
            clues = listOf(
                "زیر پردازنده سطح صاف طلایی دیده می‌شود.",
                "روی سوکت مادربرد سوراخ‌های ریز برای پین‌های سوزنی وجود دارد.",
                "تعداد و شکل بریدگی‌های کنار CPU با سوکت متفاوت است."
            ),
            options = listOf(
                "وارد کردن فشار بیشتر روی اهرم سوکت",
                "توقف فوری و انتخاب مادربرد دارای سوکت همسان با پردازنده (LGA 1700)",
                "تراشیدن بریدگی‌های کناری پردازنده",
                "افزودن خمیر حرارتی بیشتر"
            ),
            correctOptionIndex = 1,
            technicalReason = "پردازنده LGA 1700 و سوکت AM4 کاملاً از دو شرکت و معماری متفاوت هستند. هرگونه فشار باعث آسیب جدی به پردازنده و مادربرد می‌شود.",
            preventionTip = "پیش از خرید همیشه سوکت، چیپست و لیست پشتیبانی رسمی مادربرد را چک کنید."
        ),
        TroubleshootingScenario(
            id = "ts_eps_power",
            title = "روشن و خاموش شدن سریع سیستم بدون ورود به BIOS",
            difficulty = DifficultyLevel.INTERMEDIATE,
            symptom = "پس از مونتاژ، چراغ‌های کیس لحظه‌ای روشن می‌شوند اما چراغ CPU قرمز است و سیستم بالا نمی‌آید.",
            indicators = listOf("CPU LED: روشن قرمز", "24-Pin ATX: متصل", "8-Pin EPS: قطع"),
            clues = listOf(
                "کابل پهن ۲۴ پین سمت راست مادربرد وصل است.",
                "گوشه بالا سمت چپ مادربرد (نزدیک VRM) کانکتور ۸ پین خالی است.",
                "کابل‌های اضافی پاور پشت سینی کیس بسته شده‌اند."
            ),
            options = listOf(
                "اتصال کابل ۸ پین (4+4) تغذیه CPU (EPS) به سوکت بالای مادربرد",
                "جابه‌جایی کابل مانیتور به USB",
                "باز کردن درپوش باتری CMOS",
                "نصب دوباره کارت صدا"
            ),
            correctOptionIndex = 0,
            technicalReason = "کابل ۲۴ پین توان اصلی مادربرد را تأمین می‌کند، اما مدار VRM پردازنده نیازمند برق مستقیم ۱۲ ولت از کابل ۸ پین EPS است.",
            preventionTip = "در پایان مونتاژ همیشه ۴ اتصال برق اصلی را چک کنید: ۲۴ پین، ۸ پین CPU، برق GPU و برق SATA."
        ),
        TroubleshootingScenario(
            id = "ts_missing_storage",
            title = "نمایش مستقیم صفحه BIOS پس از روشن کردن سیستم",
            difficulty = DifficultyLevel.INTERMEDIATE,
            symptom = "کامپیوتر بدون مشکل تصویر می‌دهد اما هر بار مستقیماً وارد صفحه BIOS می‌شود و پیام No Bootable Device دیده می‌شود.",
            indicators = listOf("POST: موفق", "Boot Drive: یافت نشد", "SATA SSD: کابل دیتا قطع"),
            clues = listOf(
                "در لیست Storage Information در بایوس همه درگاه‌های SATA خالی (Not Present) هستند.",
                "کابل برق SATA پاور به SSD متصل است.",
                "کابل باریک دیتای SATA روی مادربرد شل شده و از جا درآمده است."
            ),
            options = listOf(
                "تعویض پردازنده با مدل سریع‌تر",
                "اتصال کامل کابل دیتای SATA به SSD و مادربرد و بررسی Boot Order در بایوس",
                "تعویض خنک‌کننده CPU",
                "اضافه کردن رم دوم"
            ),
            correctOptionIndex = 1,
            technicalReason = "حافظه‌های SATA علاوه بر کابل برق پاور به کابل دیتای مجزا برای ارتباط با مادربرد نیاز دارند. بدون آن سیستم‌عامل قابل یافتن نیست.",
            preventionTip = "پس از اتصال کابل‌های SATA، در منوی BIOS شناسایی شدن مدل درایو را تأیید کنید."
        ),
        TroubleshootingScenario(
            id = "ts_gpu_cable_wrong",
            title = "نداشتن تصویر با وجود نصب صحیح رم و پردازنده",
            difficulty = DifficultyLevel.BEGINNER,
            symptom = "سیستم کاملاً روشن می‌شود، فن کارت گرافیک می‌چرخد و چراغ دیباگ خطایی نشان نمی‌دهد، اما مانیتور پیام No Signal می‌دهد.",
            indicators = listOf("Debug LED: بدون خطا", "کارت گرافیک مجزا: نصب‌شده", "کابل HDMI: متصل به مادربرد"),
            clues = listOf(
                "پردازنده نصب‌شده مدل سری F اینتل است که گرافیک مجتمع ندارد.",
                "کابل HDMI مانیتور در قسمت بالای پشت کیس (پنل مادربرد) وصل شده است.",
                "درگاه‌های پایین‌تر پشت کیس (روی کارت گرافیک) خالی هستند."
            ),
            options = listOf(
                "انتقال کابل HDMI/DisplayPort از پنل مادربرد به خروجی خود کارت گرافیک مجزا",
                "خرید هارد دیسک جدید",
                "درآوردن باتری مادربرد",
                "تعویض کیس"
            ),
            correctOptionIndex = 0,
            technicalReason = "در سیستم‌های دارای کارت گرافیک مجزا، خروجی تصویر فعال روی خود GPU قرار دارد و درگاه‌های مادربرد غیرفعال هستند.",
            preventionTip = "هنگام وجود کارت گرافیک، همیشه کابل نمایشگر را به ردیف پایین‌تر (کارت گرافیک) وصل کنید."
        ),
        TroubleshootingScenario(
            id = "ts_thermal_throttle",
            title = "افت شدید سرعت و خاموشی ناگهانی حین رندر",
            difficulty = DifficultyLevel.ADVANCED,
            symptom = "در کارهای سبک سیستم عادی است اما پس از ۲ دقیقه اجرای برنامه سنگین، دمای CPU به ۹۹ درجه رسیده و فرکانس شدیداً سقوط می‌کند.",
            indicators = listOf("دمای بیکاری: 68°C", "دمای بار سنگین: 99°C", "فن کولر: متصل"),
            clues = listOf(
                "در آزمون عملی، خنک‌کننده به‌تازگی نصب شده است.",
                "کف مسی هیت‌سینک هنگام بررسی هنوز لایه نایلونی شفاف اخطار دارد.",
                "سرعت چرخش فن طبیعی است."
            ),
            options = listOf(
                "افزودن یک رم DDR5 دیگر",
                "باز کردن کولر، کندن برچسب محافظ کف هیت‌سینک، تمیزکاری و اعمال خمیر حرارتی تازه",
                "تغییر کابل HDMI به DisplayPort",
                "خاموش کردن چراغ‌های RGB کیس"
            ),
            correctOptionIndex = 1,
            technicalReason = "برچسب پلاستیکی کف خنک‌کننده عایق حرارت است و باعث می‌شود گرما به هیت‌سینک منتقل نشود؛ در نتیجه Thermal Throttling رخ می‌دهد.",
            preventionTip = "همیشه پیش از قرار دادن خنک‌کننده روی خمیر حرارتی، سطح تماس آن را با دست و چشم بررسی کنید."
        )
    )

    // Exact normalized zones matching our generated img_motherboard_top.jpg!
    val motherboardHotspots: List<MotherboardHotspot> = listOf(
        MotherboardHotspot(
            id = "hs_socket",
            nameFa = "سوکت پردازنده",
            nameEn = "CPU Socket",
            left = 0.43f, top = 0.24f, right = 0.61f, bottom = 0.42f,
            hint = "مربع مرکزی در نیمه بالایی مادربرد با گیره نصب خنک‌کننده در بالا و پایین.",
            explanation = "جایگاه اصلی نصب CPU که انتقال صدها سیگنال داده و توان را بر عهده دارد."
        ),
        MotherboardHotspot(
            id = "hs_ram",
            nameFa = "بانک‌های حافظه (RAM)",
            nameEn = "DIMM Slots",
            left = 0.64f, top = 0.11f, right = 0.76f, bottom = 0.46f,
            hint = "چهار شکاف عمودی باریک در سمت راست سوکت پردازنده.",
            explanation = "محل نصب ماژول‌های حافظه رم؛ چیدمان دوکاناله معمولاً A2 و B2 است."
        ),
        MotherboardHotspot(
            id = "hs_chipset",
            nameFa = "چیپست اصلی (PCH)",
            nameEn = "Chipset Heatsink",
            left = 0.59f, top = 0.58f, right = 0.75f, bottom = 0.79f,
            hint = "هیت‌سینک فلزی بزرگ مربعی در بخش پایین سمت راست برد.",
            explanation = "مرکز مدیریت درگاه‌های USB، SATA، صدا، شبکه و خطوط PCIe اضافی."
        ),
        MotherboardHotspot(
            id = "hs_pcie",
            nameFa = "اسلات‌های توسعه PCIe",
            nameEn = "PCIe Slots",
            left = 0.29f, top = 0.54f, right = 0.56f, bottom = 0.90f,
            hint = "شکاف‌های افقی بلند در بخش پایین سمت چپ مادربرد.",
            explanation = "محل نصب کارت گرافیک (در شکاف بالایی x16) و سایر کارت‌های توسعه."
        ),
        MotherboardHotspot(
            id = "hs_io",
            nameFa = "درگاه‌های ورودی و خروجی",
            nameEn = "Rear I/O Ports",
            left = 0.19f, top = 0.09f, right = 0.26f, bottom = 0.52f,
            hint = "ردیف پورت‌های فلزی و رنگی در لبه سمت چپ مادربرد.",
            explanation = "رابط‌های USB، تصویر، شبکه RJ45 و صدا برای ارتباط با تجهیزات بیرونی."
        ),
        MotherboardHotspot(
            id = "hs_sata",
            nameFa = "درگاه‌های SATA",
            nameEn = "SATA Connectors",
            left = 0.61f, top = 0.87f, right = 0.81f, bottom = 0.95f,
            hint = "کانکتورهای کوچک ردیف‌شده در لبه پایین سمت راست مادربرد.",
            explanation = "محل اتصال کابل دیتای درایوهای HDD و SSD ۲.۵ اینچی."
        )
    )

    val errorFinderCases: List<HardwareErrorCase> = listOf(
        HardwareErrorCase(
            id = "err_case_1",
            title = "پرونده ۱: سیستم گیمینگ دانشجویی",
            items = listOf(
                HardwareErrorItem("e1", "مادربرد B760M (سوکت LGA 1700)", "فرم فاکتور Micro-ATX با پشتیبانی از DDR5", false, "صحیح و سازگار با کیس Mid-Tower."),
                HardwareErrorItem("e2", "پردازنده AMD Ryzen 5 7600", "سوکت AM5 نصب‌شده روی برد LGA 1700", true, "باید پردازنده LGA 1700 (مثلاً Core i5-13400) یا مادربرد AM5 انتخاب شود."),
                HardwareErrorItem("e3", "رم ۲×۸GB DDR4-3200", "نصب روی مادربرد مخصوص DDR5", true, "مادربرد DDR5 فقط از ماژول DDR5 پشتیبانی می‌کند."),
                HardwareErrorItem("e4", "اس‌اس‌دی 1TB M.2 NVMe", "نصب‌شده در اسلات M.2 و پیچ‌شده", false, "انتخاب و نصب کاملاً صحیح است."),
                HardwareErrorItem("e5", "کابل HDMI متصل به مادربرد", "با وجود نصب کارت گرافیک مجزا RTX 4060", true, "کابل مانیتور باید به خروجی خود کارت گرافیک وصل شود.")
            ),
            summaryExplanation = "در این پیکربندی ۳ خطای مهم وجود دارد: ناسازگاری سوکت CPU، ناسازگاری نسل رم DDR4 روی برد DDR5 و اتصال اشتباه کابل تصویر."
        ),
        HardwareErrorCase(
            id = "err_case_2",
            title = "پرونده ۲: ایستگاه کاری طراحی سه‌بعدی",
            items = listOf(
                HardwareErrorItem("e2_1", "مادربرد ATX داخل کیس Mini-ITX", "کیس فقط اندازه ۱۷۰×۱۷۰ میلی‌متر می‌پذیرد", true, "مادربرد ATX داخل کیس Mini-ITX جا نمی‌شود؛ نیاز به کیس ATX است."),
                HardwareErrorItem("e2_2", "رم نصب‌شده در A1 و A2", "روی مادربرد دارای ۴ اسلات حافظه", true, "برای فعال شدن Dual-Channel باید در شکاف‌های A2 و B2 نصب شود."),
                HardwareErrorItem("e2_3", "خنک‌کننده AIO 240mm با خمیر حرارتی", "برچسب پلاستیکی کف کولر برداشته شده", false, "نصب صحیح و مناسب پردازنده پرمصرف."),
                HardwareErrorItem("e2_4", "منبع تغذیه 750W 80+ Gold", "کابل 24-pin و 8-pin EPS متصل‌اند", false, "توان و اتصالات برق کاملاً مناسب هستند."),
                HardwareErrorItem("e2_5", "کارت گرافیک در پایین‌ترین اسلات PCIe x4", "اسلات بالایی x16 خالی رها شده", true, "کارت گرافیک اصلی باید در بالاترین شکاف PCIe x16 نصب شود.")
            ),
            summaryExplanation = "در این سیستم سه ایراد چیدمان و سازگاری وجود داشت: اندازه کیس، چیدمان تک‌کاناله رم و قرارگیری GPU در اسلات کم‌سرعت."
        )
    )

    val achievements: List<AchievementDef> = listOf(
        AchievementDef("first_lesson", "اولین درس", "First Lesson", "اولین درس آموزشی خود را با موفقیت به پایان برسانید.", "تکمیل ۱ درس", "book", 50),
        AchievementDef("motherboard_expert", "استاد مادربرد", "Motherboard Expert", "تمام ۶ مبحث فصل اول (مادربرد) را تکمیل کنید.", "۶/۶ درس مادربرد", "memory", 120),
        AchievementDef("cpu_specialist", "متخصص پردازنده", "CPU Specialist", "تمام ۵ مبحث فصل دوم (پردازنده) را تکمیل کنید.", "۵/۵ درس پردازنده", "speed", 120),
        AchievementDef("assembly_expert", "مونتاژکار حرفه‌ای", "Assembly Expert", "یک مونتاژ مجازی کامل و سازگار را با موفقیت بوت کنید.", "۱ مونتاژ موفق", "build", 100),
        AchievementDef("troubleshoot_expert", "استاد عیب‌یابی", "Troubleshooting Expert", "حداقل ۳ سناریوی شبیه‌ساز عیب‌یابی را درست حل کنید.", "۳ سناریوی موفق", "troubleshoot", 100),
        AchievementDef("quiz_master", "قهرمان آزمون", "Quiz Master", "در یک آزمون آفلاین نمره ۸۰٪ یا بالاتر کسب کنید.", "آزمون ≥ ۸۰٪", "quiz", 90),
        AchievementDef("game_champion", "بازیکن برتر", "Hardware Gamer", "حداقل ۳ بازی آموزشی سخت‌افزار را با موفقیت تمام کنید.", "۳ برد بازی", "game", 80),
        AchievementDef("scholar_all", "دانش‌آموخته سخت‌افزار", "Full Curriculum", "هر ۱۱ درس رسمی دو فصل مادربرد و پردازنده را تکمیل کنید.", "۱۱/۱۱ درس", "school", 200)
    )

    val mediaGuides: List<MediaGuide> = listOf(
        MediaGuide(
            id = "mg_mb_tour",
            title = "راهنمای تصویری: شناخت نواحی مادربرد",
            category = "مادربرد",
            durationLabel = "۵ اسلاید آموزشی",
            description = "مرور گام‌به‌گام مهم‌ترین بخش‌های یک مادربرد ATX واقعی همراه با نکات مونتاژ.",
            coverRes = R.drawable.img_motherboard_top,
            steps = listOf(
                MediaGuideStep("۱. بررسی فرم فاکتور", "ابعاد ATX، Micro-ATX و Mini-ITX و هم‌راستایی پایه‌های برنجی کف کیس را قبل از پیچ کردن برد بسنجید.", "هرگز برد را بدون پایه Standoff مستقیم روی بدنه فلزی کیس نبندید.", R.drawable.img_motherboard_top),
                MediaGuideStep("۲. سوکت پردازنده (LGA/PGA)", "در مرکز نیمه بالایی برد قرار دارد. مثلث طلایی روی پردازنده باید دقیقاً منطبق بر علامت سوکت باشد.", "در سوکت LGA هیچ ابزاری را به پین‌های ظریف داخل سوکت نزدیک نکنید.", R.drawable.img_cpu_chip),
                MediaGuideStep("۳. بانک‌های رم (DIMM)", "در سمت راست سوکت پردازنده قرار دارند. برای دو ماژول رم، شکاف‌های A2 و B2 را انتخاب کنید.", "فشار عمودی یکنواخت وارد کنید تا هر دو قفل به‌طور کامل بسته شوند.", R.drawable.img_motherboard_top),
                MediaGuideStep("۴. شکاف توسعه و M.2", "بالاترین اسلات PCIe x16 مستقیم به پردازنده وصل است و بهترین محل برای کارت گرافیک محسوب می‌شود.", "هنگام خارج کردن GPU ابتدا ضامن انتهای اسلات را آزاد کنید.", R.drawable.img_pc_internals),
                MediaGuideStep("۵. چیپست و درگاه‌های I/O", "چیپست زیر هیت‌سینک پایین سمت راست قرار دارد و درگاه‌های خارجی در لبه چپ مادربرد چیده شده‌اند.", "در صورت داشتن کارت گرافیک مجزا، مانیتور را به خروجی GPU بزنید.", R.drawable.img_hero_lab)
            )
        ),
        MediaGuide(
            id = "mg_cpu_install",
            title = "آموزش گام‌به‌گام: نصب ایمن پردازنده و خنک‌کننده",
            category = "پردازنده",
            durationLabel = "۴ اسلاید آموزشی",
            description = "مراحل اصولی نصب CPU بدون آسیب به پین‌ها و مدیریت حرارت.",
            coverRes = R.drawable.img_cpu_chip,
            steps = listOf(
                MediaGuideStep("۱. تطبیق سوکت و بایوس", "پیش از باز کردن جعبه، مطمئن شوید سوکت و نسخه BIOS مادربرد با پردازنده کاملاً سازگار است.", "مادربرد AM5 با پردازنده LGA 1700 سازگار نیست.", R.drawable.img_cpu_chip),
                MediaGuideStep("۲. قرار دادن CPU روی سوکت", "اهرم ZIF را آزاد کرده و پردازنده را با تراز کردن مثلث گوشه بدون فشار درون سوکت بگذارید.", "هرگز از نیروی زیاد برای بستن اهرم اگر CPU کج است استفاده نکنید.", R.drawable.img_motherboard_top),
                MediaGuideStep("۳. خمیر حرارتی و کندن برچسب", "مقدار کوچکی خمیر حرارتی در مرکز سطح فلزی بزنید و حتماً برچسب محافظ کف هیت‌سینک را جدا کنید.", "باقی ماندن نایلون کف کولر باعث Thermal Throttling شدید می‌شود.", R.drawable.img_hero_lab),
                MediaGuideStep("۴. اتصال فن و تست اولیه", "سوکت ۴ پین فن خنک‌کننده را به هدر CPU_FAN روی مادربرد بزنید تا کنترل دور خودکار فعال شود.", "در اولین روشن شدن، دمای CPU را درون BIOS بررسی کنید.", R.drawable.img_pc_internals)
            )
        ),
        MediaGuide(
            id = "mg_pc_airflow",
            title = "اصول چیدمان داخلی و مدیریت کابل در کیس",
            category = "مونتاژ",
            durationLabel = "۳ اسلاید آموزشی",
            description = "چگونه جریان هوای تمیز و اتصال مطمئن کابل‌های پاور داشته باشیم.",
            coverRes = R.drawable.img_pc_internals,
            steps = listOf(
                MediaGuideStep("۱. مسیر جریان هوا (Airflow)", "فن‌های جلویی هوای خنک را وارد کرده و فن پشتی و بالایی هوای گرم را خارج می‌کنند.", "فشار مثبت ملایم باعث ورود گردوغبار کمتر به کیس می‌شود.", R.drawable.img_pc_internals),
                MediaGuideStep("۲. اتصال کابل‌های اصلی تغذیه", "کابل ۲۴ پین مادربرد، ۸ پین EPS پردازنده و کابل PCIe کارت گرافیک را محکم جا بزنید.", "کابل‌های اضافی را پشت سینی مادربرد مرتب ببندید.", R.drawable.img_hero_lab),
                MediaGuideStep("۳. بررسی نهایی پیش از پاور", "اتصال رم، پیچ کارت گرافیک، خنک‌کننده و قرار داشتن کلید پاور روی حالت I را پیش از فشردن دکمه استارت چک کنید.", "برای تست ایمن اولیه از محافظ برق استاندارد استفاده نمایید.", R.drawable.img_pc_internals)
            )
        )
    )
}
