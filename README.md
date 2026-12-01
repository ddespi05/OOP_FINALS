# Spaghetti S-OOP: ITMC212 Final Project

Team Members: Andre Emmanuel R. Del Ayre, Dwine Matthew P. Despi, Olyn B. Francisco, and Salvador N. Baylon II

## Tano Arog Kaini ang Ginamit Ta?
Sa lumang code, paulit-ulit lang si mga variables asin methods garo copy-paste lang baga HAHAHAHA. Tapos igwa pa ning sarong dakulang interface na pinipirit gamiton kan gabos maski dai man ninda kaipuhan si ibang methods, naka-public gabos na fields, tsaka may mga delikadong type casts na nagpa-crash.

Kaya naggamit kita ning abstract class (`UniversityEntity`) para nakasararo na sa sarong lugar si mga pareparehong details (inheritance) asin naka `private`/`protected` na si mga fields para safe (encapsulation). Sinuhay man ta sa `model` folder si `CourseItem` pati si 5 role classes (`RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, `ExternalAuditor`) para may sadiri sindang rules, tapos naggibo ako ning saradit na interfaces (`Discountable`, `GrantEligible`, `StipendEarner`) para suway-suway tsaka malinig si discounts, grants, at saka si stipends para safe man pag gamit ning polymorphism sa main menu.

## Progress sa Overleaf
Naka-setup na si Overleaf paper. Nakalaag na si title page ta sa project title(Dae ako sure kung iyo yan pero yan nakakaag once tigparun ko sa overleaf o machange title), course info, tsaka si pangaran ta gabos na apat. Ready na si mga chapters pero dae man ko sure kung iyo man yan HAHAHAHA

## Ano na ang Plano (inda)?
1. I-pull na nindo ini sa VS Code para igwa na kamo kan backup kan lumang code (`legacy`), su tulong interfaces (`src/contracts`), asin mga models (`src/model`: `CourseItem`, `UniversityEntity`, `RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, `ExternalAuditor`).
2. Bukai na sana si shared Overleaf project para mahiling nindo si layout kan paper.
3. Tapos na gabos si 5 role classes sa `model` (`RegularUndergrad` (Done), `GraduateStudent` (Done), `InternationalExchangeStudent` (Done), `TeachingAssistant` (Done), `ExternalAuditor` (Done)). Sunod ay gigibuhon ta na si `Main.java` sa `src/controller` (dae pa yan mahihiling sa GitHub ta mayo pa laman su folder). (AI na sana kung ano sunod HAHAHAA)
