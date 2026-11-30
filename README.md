# Spaghetti S-OOP: ITMC212 Final Project

Team Members: Andre Emmanuel R. Del Ayre, Dwine Matthew P. Despi, Olyn B. Francisco, and Salvador N. Baylon II

## Ngaa Abstraction ang Ginamit Ta? (Why Abstraction)
Sa lumang code, paulit-ulit lang si mga variables asin methods garo copy-paste lang baga HAHAHAHA. Tapos igwa pa ning sarong dakulang interface na pinipirit gamiton kan gabos maski dai man ninda kaipuhan si ibang methods.

Kaya naggamit kita ning abstract (`UniversityEntity`) para nakasararo na sa sarong lugar si mga pareparehong details. Arog kan ID, full name, enrolled courses, balance, asin clearance. So, ang kada student o staff role may sadiring rules sa tuition, units, asin clearance na dai na kaipuhan mag ulit ning code. Naggibo man ko ning saradit na interfaces (`Discountable`, `GrantEligible`, asin `StipendEarner`) para suway suway tsaka malinig si discounts, grants, at saka si stipends.

## Progress sa Overleaf
Naka-setup na si Overleaf paper. Nakalaag na si title page ta sa project title(Dae ako sure kung iyo yan pero yan nakakaag once tigparun ko sa overleaf o machange title), course info, tsaka si pangaran ta gabos na apat. Ready na si mga chapters pero dae man ko sure kung iyo man yan HAHAHAHA
## Ano na ang Plano (inda)?
1. I-pull na nindo ini sa VS Code para igwa na kamo kan backup kan lumang code asin mga starter files (`CourseItem`, `UniversityEntity`, asin su tulong interfaces).
2. Bukai na sana si shared Overleaf project para mahiling nindo si layout kan paper.
3. Sunod ay gigibuhon ta na si 5 role classes (`RegularUndergrad`(Done), `GraduateStudent`(Done), `InternationalExchangeStudent`(Done), `TeachingAssistant`(Done), `ExternalAuditor`) pati si main menu. (AI na sana kung ano sunod HAHAHAA)