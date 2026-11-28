package cz.natsu.automation.engine

/**
 * Longer help shown by the (?) button on a block card – what the block can do,
 * with examples. Only blocks that need more than their one-line description.
 */
object BlockHelp {
    fun of(type: String): String? =
        (if (cz.natsu.automation.i18n.I18n.english) BlockHelpEn.texts[type] else null) ?: texts[type]

    private val texts = mapOf(
        "home_card" to """
            Karta na úvodní obrazovce aplikace: nadpis, text, ikona, průběh a až dvě tlačítka. Karta se stejným názvem (id) se přepíše.

            Zbývající čas v textu
            • {zbyva} (anglicky {left}) v nadpisu nebo textu se nahradí zbývajícím časem odpočtu: „1 h 5 min“, „20 min“, „45 s“
            • příklad: Hotovo za {zbyva}

            Odpočet
            • Za dobu: 90, 1:30 nebo 1:00:00
            • Do času: 18:30 (když už dnes prošel, je to zítra)
            • karta ukazuje lištu a „zbývá 19:59“ a zůstává i po skončení běhu, s odpočtem i po zavření aplikace
            • Po doběhnutí kartu odebrat – na konci karta sama zmizí

            Co se má při odpočtu stát (Naplánovat spuštění)
            Karta jen odpočítává. Akce v průběhu přidáš bloky Naplánovat spuštění za tímto blokem – každý blok jedno spuštění, takže milníků může být kolik chceš:
            • Když na kartě zbývá 20:00 → automatizace s upozorněním
            • Při průběhu odpočtu karty 90 → jiná automatizace
            • Když na kartě zbývá 0 → co se stane na konci

            Spuštěná automatizace dostane Vstup, který bloku zadáš – třeba název karty, aby ji blokem Upravit kartu změnila („Bacha, zbývá jen {zbyva}!“), nebo text do oznámení. Plány patří kartě: když kartu zavřeš, odebereš nebo zobrazíš s jiným odpočtem, zruší se.

            Tlačítka
            • Odpovědět – blok Počkat na tlačítko karty vrátí jeho text
            • Zastavit tento běh – třeba Zrušit u stahování
            • Spustit automatizaci – se zadaným Vstupem (prázdný = text tlačítka), funguje i po skončení běhu
            • Jen zavřít kartu
        """.trimIndent(),

        "home_card_edit" to """
            Změní jen to, co vyplníš – nadpis, text, ikonu nebo průběh. Prázdné pole nechá původní hodnotu. Odpočet, tlačítka a naplánovaná spuštění karty zůstanou.

            • {zbyva} (anglicky {left}) v nadpisu nebo textu ukazuje zbývající čas odpočtu karty
            • typické použití: automatizace spuštěná blokem Naplánovat spuštění dostane název karty jako Vstup a do pole Název karty dá proměnnou Vstup

            Příklad: Text = Bacha, zbývá jen {zbyva}!, Ikona = warning
        """.trimIndent(),

        "schedule_run" to """
            Spustí vybranou automatizaci později, i když je aplikace zavřená. Kdy:
            • Za dobu – 90, 1:30 nebo 1:00:00 od teď
            • V čase – 18:30 (dnes, nebo zítra, když už prošel)
            • Když na kartě zbývá – 20:00 před koncem odpočtu karty
            • Při průběhu odpočtu karty – 90 = když uběhne 90 % času

            Vstup pro automatizaci dostane spuštěná automatizace jako proměnnou Vstup (třeba název karty nebo text oznámení). Typ spuštění je „Naplánované spuštění“.

            Víc milníků = víc těchto bloků. Plán vázaný na kartu zmizí, když kartu zavřeš, odebereš nebo jí dáš jiný odpočet. Název plánu je nepovinný: plán se stejným názvem ten starý nahradí a blok Zrušit naplánované spuštění ho podle něj zruší. Výstupem je čas, kdy se automatizace spustí.
        """.trimIndent(),

        "math" to """
            Jednoduchý zápis: dvě čísla a operace (+ − × ÷, zbytek po dělení).

            Expert – výraz zapsaný textem. Čísla můžeš vkládat z proměnných.

            Operace
            • + − sčítání, odčítání
            • * nebo × násobení, / nebo : dělení
            • % zbytek po dělení (10 % 3 = 1)
            • ^ mocnina (2 ^ 10 = 1024)
            • závorky ( ) určují pořadí

            Funkce (argumenty odděluj středníkem ;)
            • round(x) a round(x; míst) – zaokrouhlení
            • floor(x) dolů, ceil(x) nahoru
            • abs(x) absolutní hodnota, sqrt(x) odmocnina
            • min(a; b; …), max(a; b; …)

            Čísla
            • desetinná čárka i tečka: 1,5 = 1.5
            • mezery mezi tisíci se ignorují: 1 000 000

            Příklady
            • cena * 1,21 → cena s DPH
            • round(součet / počet; 2) → průměr na 2 místa
            • max(0; zůstatek - platba)
            • (teplota * 9 / 5) + 32 → °C na °F
        """.trimIndent(),

        "json_get" to """
            Cesta říká, kde v JSON hodnota je.

            • name → hodnota klíče name
            • user.address.city → vnořené objekty
            • items[0] → první položka pole, items[-1] poslední
            • items[*].url → url ze všech položek (vrátí seznam)
            • ["klíč s mezerou"] → klíč se zvláštními znaky
            • prázdná cesta → celý JSON

            Objekty a pole se vrací jako JSON, takže je jde dát dalšímu bloku
            Získat z JSON, Pro každou položku nebo Práce se seznamem.

            U odpovědi HTTP požadavku je tělo pod body: body.items[0].title,
            stavový kód je status.
        """.trimIndent(),

        "json_build" to """
            Každý řádek je klíč: hodnota.

            • title: Ahoj → {"title": "Ahoj"}
            • user.id: 42 → vnořený objekt {"user": {"id": 42}}
            • tags: ["a", "b"] → pole
            • hotovo: true → true / false

            S přepínačem „Čísla a true / false jako hodnoty“ se 42 uloží jako číslo,
            bez něj jako text "42".

            Pole z řádků: každý řádek je jedna položka.
        """.trimIndent(),

        "http_request" to """
            Výsledek je objekt:
            {
              "status": 200,
              "ok": true,
              "headers": { "content-type": … },
              "body": … (JSON jako JSON, jinak text),
              "file": "file://…" (jen při uložení do souboru)
            }
            Hodnoty z něj vytáhneš blokem Získat z JSON: status, body.items[0].url…

            Hlavičky: každá na řádek, Authorization: Bearer 🔑token
            (klíč vlož jako tajnou hodnotu, do exportu se nedostane).

            Tělo
            • JSON – text JSON nebo výstup bloku Vytvořit JSON
            • Formulář – řádky klíč=hodnota
            • Multipart – klíč=hodnota, soubor jako foto=@výstup bloku Vybrat soubor
            • Celý soubor – pošle soubor jako tělo

            Při chybě 4xx / 5xx akce skončí, pokud nevypneš „Chyba, když server vrátí…“
            nebo krok nedáš do bloku Zkusit.
        """.trimIndent(),

        "try" to """
            Když některý krok uvnitř selže (síť, API, neplatný JSON…), akce neskončí.

            • Pokusů celkem – kolikrát kroky zkusit, než se to vzdá
            • Pauza – kolik sekund počkat před dalším pokusem
            • Pauzu pokaždé zdvojnásobit – 2 s, 4 s, 8 s…, ať má server čas se vzpamatovat
            • Když selže – kroky, které se spustí po posledním neúspěšném pokusu
            • výstup bloku Zkusit je text chyby (prázdný, když vše prošlo)

            Zkusit jde vnořovat i dávat do opakování. Dohromady s blokem Časový
            limit uvnitř dá „zkus to nejdéle 10 s, jinak udělej něco jiného“.
        """.trimIndent(),

        "lock" to """
            Kroky uvnitř dělá vždy jen jedno kolo nebo větev. Ostatní, které k
            bloku dojdou, počkají, až ten před nimi skončí.

            K čemu to je: souběžná kola sdílejí proměnné. Když dvě kola najednou
            přečtou součet 10, obě přičtou svoje a uloží, jedno přičtení se
            ztratí. Uvnitř Jeden po druhém se to stát nemůže.

            Příklad – součet z několika API najednou
            • Pro každou položku (souběžně)
            •     HTTP požadavek, Získat z JSON → cena
            •     Jeden po druhém
            •         Vypočítat soucet + cena
            •         Nastavit proměnnou soucet
            •     Konec Jeden po druhém
            • Konec opakování

            Pomalé kroky (HTTP požadavek) nech venku – uvnitř by na sebe kola
            čekala a souběh by byl k ničemu. Dovnitř patří jen to krátké, co
            pracuje se společnou proměnnou.

            Název zámku: bloky se stejným názvem se střídají spolu, bloky s
            různými názvy na sebe nečekají. Prázdný název je jeden společný zámek.

            Na jedno přičtení, připojení textu nebo přidání do seznamu stačí blok
            Změnit proměnnou – ten zámek nepotřebuje.
        """.trimIndent(),

        "change_variable" to """
            Změní proměnnou podle toho, co v ní je – jedním krokem.

            • Přičíst číslo – prázdná proměnná se bere jako 0; odečteš záporným číslem
            • Připojit text na konec
            • Přidat položku do seznamu – z proměnné se stane JSON pole

            Na rozdíl od dvojice „Vypočítat + Nastavit proměnnou“ se mezi přečtení
            a uložení nic nevejde, takže se dá použít i v souběžném opakování:
            deset kol může najednou přičítat do jednoho součtu a nic se neztratí.

            Když potřebuješ s proměnnou udělat víc kroků naráz (přečíst, rozhodnout
            se, uložit), zavři je do bloku Jeden po druhém.
        """.trimIndent(),

        "widget_set" to """
            Widget na ploše z HTML. Automatizace musí mít ve Spouštěčích zapnutý Widget na ploše; widget přidáš dlouhým stiskem plochy → Widgety → Automation a vybereš automatizaci.

            Jak se kreslí
            • HTML se vykreslí do obrázku přesně ve velikosti widgetu: 1 CSS px = 1 dp
            • velikost vrátí blok Údaje z události (Widget – šířka / výška), tmavý režim taky
            • JavaScript běží jen při vykreslení – stránka se pak nedá posouvat ani psát do ní
            • na pozadí dej height:100vh a border-radius, rohy mimo něj zůstanou průhledné
            • obrázky a písma z internetu jen se zapnutým Povolit internet

            Kdy se kreslí znovu
            • po přidání, změně velikosti, klepnutí, uložení automatizace a každých 30 minut
            • blokem Obnovit widget z jiné automatizace (třeba po události)

            Klepání na části stránky
            • prvek s data-tap="hodnota" jde na ploše klepnout: widget se překreslí a automatizace dostane hodnotu jako Vstup (prázdný Vstup = obyčejné obnovení)
            • data-run="Název automatizace" spustí jinou automatizaci (jde i její číslo), data-input="…" jí předá Vstup
            • nejvýš 24 takových prvků; jinde platí Po klepnutí
            • Android 12 a novější trefí prvek přesně; Android 9–11 dělí widget na mřížku 8 × 8 políček, takže malé prvky těsně vedle sebe se můžou splést

            Příklad: záložky
            <div data-tap="baterie">Baterie</div> <div data-tap="cas">Čas</div> a ve skriptu stránky: var mode = "{Vstup}" || "baterie" – podle něj ukaž jednu nebo druhou část (ukázka Widget z HTML: baterie).

            Velikost
            Widget jde do launcheru jako jedna zpráva; nad 500 kB se nepošle. Kolik zabírá, ukáže Náhled widgetu ve Spouštěčích.
        """.trimIndent(),

        "widget_build" to """
            Widget na ploše z opravdových částí Androidu – rychlejší než HTML, s tlačítky a seznamem, který jde posouvat. Automatizace musí mít ve Spouštěčích zapnutý Widget na ploše.

            Části (dej je dovnitř tohohle bloku)
            • Widget: řádek / sloupec – části vedle sebe nebo pod sebou, s pozadím a okrajem
            • Widget: text, tlačítko, obrázek, průběh, mezera
            • Widget: posouvací seznam – každý blok uvnitř je jedna položka; položky z dat udělá blok Opakovat nebo Pro každou položku uvnitř seznamu; nejvýš 4 seznamy

            Šířka části
            • Podle obsahu, Celá šířka, nebo Vyplnit zbylé místo (odsune další části na kraj)

            Klepnutí
            • Překreslit widget se vstupem – automatizace widgetu dostane vstup jako Vstup a podle něj může ukázat něco jiného (záložky, další stránka, vybraná položka)
            • Spustit automatizaci se vstupem – spustí jinou automatizaci na pozadí

            Seznam si na Androidu 12+ po překreslení drží, kam byl posunutý; starší Android ho posune na položku, na kterou se klepnulo.

            Velikost
            Widget jde do launcheru jako jedna zpráva; nad 500 kB se nepošle (chyba je v historii běhů). Kolik zabírá, ukáže Náhled widgetu ve Spouštěčích; zapnuté Hlásit velikost pošle oznámení už od 250 kB.
        """.trimIndent(),

        "html_window" to """
            Tvoje vlastní stránka v okně aplikace – HTML, CSS i JavaScript
            v poli HTML stránky (nebo z proměnné, třeba z Přečíst soubor).

            Stránka → automatizace
            • automation.call("akce", data) vrátí Promise s odpovědí
            • kroky uvnitř bloku se pustí pro každé volání, jedno po druhém
            • hodnota bloku je {"action": "akce", "data": …} – vezmi ji
              blokem Hodnota z JSON (cesta action, data.id…)
            • odpovědí je výsledek posledního kroku, nebo Vrátit výsledek
              (uvnitř okna jen odpoví stránce, automatizace běží dál)
            • chyba v krocích volání odmítne: catch (e) → e.message
            • odpověď, která je JSON, dostane stránka jako objekt

            Automatizace → stránka
            • blok Poslat do okna → automation.on("událost", data => …)

            Zavření
            • automation.close(hodnota) – hodnota je pak výstupem bloku
            • tlačítko Zavřít nebo Zpět – výstup je prázdný
            • lišta se Zavřít je tu s nadpisem, nebo vždy s přepínačem

            Zobrazení
            • Přes celou obrazovku, nebo Zespodu do půlky
            • zespodu: tažením za úchyt nahoře okno roztáhneš na celou
              obrazovku, stažením dolů ho zavřeš, klepnutím přepneš velikost

            Bezpečnost
            • stránka nevidí soubory telefonu; internet jen s přepínačem
            • odkazy se otevřou v prohlížeči
            • Zakázat snímky obrazovky – okno nejde vyfotit ani nahrát
            • alert(), confirm() a prompt() fungují

            Příklad: ukázka Zabezpečený zápisník.
        """.trimIndent(),

        "derive_key" to """
            Heslo se nikdy nepoužívá přímo – udělá se z něj klíč (PBKDF2,
            SHA-256). Je to schválně pomalé, aby hádání hesel trvalo věky.

            Sůl je náhodný kousek, který se přimíchá k heslu:
            • prázdná – nová sůl (první zašifrování)
            • dříve zašifrovaný text (enc1:…) – vezme se sůl z něj, takže
              stejné heslo dá stejný klíč jako tehdy

            Ověření hesla
            1. poprvé zašifruj „ok“ a ulož to (kontrola)
            2. příště: Klíč z hesla se solí z kontroly
            3. Zkusit { Dešifrovat kontrolu } – chyba = špatné heslo

            Klíč (key1:…) se v záznamu běhu neukazuje. Neukládej ho
            nezamčený – na zapamatování je Zamknout otiskem prstu.
        """.trimIndent(),

        "bio_lock" to """
            Zamčení hodnoty klíčem v bezpečném čipu telefonu. Klíč
            telefon nikdy nevydá a použije ho jen po přiložení prstu.

            Typicky: po zadání hesla zamkni Klíč z hesla a výsledek ulož
            blokem Uložit hodnotu. Příště:
            Zkusit { Odemknout otiskem prstu } Když selže { zeptat se na heslo }

            • zamčená hodnota (bio1:…) nejde odemknout v jiném telefonu
            • po přidání nového otisku v nastavení telefonu přestane fungovat
              (pravidlo Androidu) – zamkni ji pak znovu
            • Název zámku odděluje klíče různých automatizací
            • blok Smazat zámek otisku klíč z telefonu odstraní (úklid)
        """.trimIndent(),

        "time_limit" to """
            Kroky uvnitř musí doběhnout do zadané doby. Když to nestihnou,
            zastaví se a blok skončí chybou „kroky se nestihly“.

            Chybu zachytíš blokem Zkusit kolem – a ve větvi Když selže uděláš
            něco jiného (zkusíš záložní server, ohlásíš to…).

            Při krokování v editoru se limit nepočítá, ať si můžeš kroky v klidu
            prohlédnout.
        """.trimIndent(),

        "location" to """
            Zjistí, kde telefon právě je (Wi-Fi, vysílače, GPS – co je zrovna po
            ruce). Když se nová poloha do 15 s nenajde, vrátí poslední známou.

            • šířka,délka – třeba 50.075500,14.437800; vlož rovnou do odkazu
              https://maps.google.com/?q=… nebo do geo:
            • JSON – {"lat":…, "lon":…, "accuracy":…}; přesnost je v metrech,
              hodnoty vytáhneš blokem Získat z JSON

            Adresu ze souřadnic udělá blok Adresa z polohy.

            Z událostí na pozadí potřebuje polohu povolenou „Vždy“.
        """.trimIndent(),

        "qr_read" to """
            Najde v obrázku QR kód nebo čárový kód (EAN, Code 128…) a vrátí,
            co v něm je.

            Obrázek dodá jiný blok:
            • Vyfotit – namíříš na kód a vyfotíš
            • Vybrat soubor / obrázek – snímek obrazovky nebo fotka z galerie
            • adresa https://… obrázku na webu

            Výstup je text kódu: odkaz otevřeš blokem Otevřít odkaz, číslo
            zboží pošleš do API…
        """.trimIndent(),

        "for_each" to """
            Seznam může být JSON pole ["a", "b"] nebo text s jednou položkou na řádek.

            Výstup bloku je aktuální položka. U pole objektů je to celý objekt –
            jeho části vytáhneš blokem Získat z JSON.

            Kolikáté kolo běží, zjistíš blokem Pořadí v opakování. Opakování
            ukončíš nebo přeskočíš blokem Ukončit / přeskočit kolo.

            Souběžně: všechna kola běží najednou (nejvýš tolik, kolik nastavíš) –
            třeba deset API volání místo čekání na jedno po druhém. Každé kolo má
            svou položku, své Pořadí v opakování a své výstupy kroků, takže se
            kola nepletou. Proměnné (Nastavit proměnnou) jsou ale společné a kola
            si je přepisují. Sčítej proto blokem Změnit proměnnou, nebo kroky
            „přečti, spočítej, ulož“ zavři do bloku Jeden po druhém.

            Výsledky dostaneš přes „Výsledky kol uložit do proměnné“: po konci je
            v ní seznam s výstupem posledního kroku každého kola, v pořadí
            položek.

            Ukončit opakování v jednom kole ho ukončí celé: ostatní kola se
            zastaví a kroky po opakování mají hodnoty toho kola – „kdo první
            najde, vyhrává“. Stejně tak chyba v jednom kole zastaví ostatní a je
            chybou celého opakování; má-li ji kolo přežít, dej jeho kroky do
            Zkusit. Pauza mezi starty kol rozloží požadavky v čase, když API
            omezuje, kolik jich smí přijít za sekundu.
        """.trimIndent(),

        "repeat" to """
            Výstup bloku je číslo kola (od 1).

            Souběžně: všechna kola běží najednou (nejvýš tolik, kolik nastavíš) –
            třeba deset API volání místo čekání na jedno po druhém. Každé kolo má
            svou položku, své Pořadí v opakování a své výstupy kroků, takže se
            kola nepletou. Proměnné (Nastavit proměnnou) jsou ale společné a kola
            si je přepisují. Sčítej proto blokem Změnit proměnnou, nebo kroky
            „přečti, spočítej, ulož“ zavři do bloku Jeden po druhém.

            Výsledky dostaneš přes „Výsledky kol uložit do proměnné“: po konci je
            v ní seznam s výstupem posledního kroku každého kola, v pořadí
            položek.

            Ukončit opakování v jednom kole ho ukončí celé: ostatní kola se
            zastaví a kroky po opakování mají hodnoty toho kola – „kdo první
            najde, vyhrává“. Stejně tak chyba v jednom kole zastaví ostatní a je
            chybou celého opakování; má-li ji kolo přežít, dej jeho kroky do
            Zkusit. Pauza mezi starty kol rozloží požadavky v čase, když API
            omezuje, kolik jich smí přijít za sekundu.
        """.trimIndent(),

        "list" to """
            Seznam je JSON pole nebo text s jednou položkou na řádek.
            Výsledný seznam je vždy JSON pole.

            • Položka na pozici – počítá se od 1, -1 je poslední
            • Rozdělit text – podle oddělovače (prázdný = nový řádek)
            • Součet, průměr, minimum, maximum – jen pro čísla
            • Seřadit – čísla podle hodnoty, text abecedně
        """.trimIndent(),

        "store_set" to """
            Hodnota zůstane uložená i po skončení akce, příští spuštění ji načte
            blokem Načíst hodnotu.

            • Jen pro tuto automatizaci (výchozí) – každá automatizace má svoje,
              názvy jako last_state se nepřepisují
            • Sdílená – jedna hodnota pro všechny automatizace

            Uložené hodnoty vidíš a můžeš upravit v nastavení automatizace
            (sdílené v Nastavení aplikace).
        """.trimIndent(),

        "type_of" to """
            Vrátí, co je hodnota zač:
            • číslo – 42, -1,5, 1e3
            • text – cokoli jiného
            • objekt – JSON {…}
            • seznam – JSON pole […]
            • ano/ne – true nebo false
            • prázdné – nic, mezery nebo null

            Hodí se do podmínky Pokud: Pokud typ je rovno „seznam“…
        """.trimIndent(),

        "script" to SCRIPT,
        "if" to CONDITION,
        "else_if" to CONDITION,
        "while" to CONDITION,

        "send_intent" to """
            Intent je zpráva pro jinou aplikaci. Co přesně poslat, najdeš v dokumentaci
            té aplikace (hledej „intent“, „Tasker“ nebo „automation“).

            Co udělat
            • Otevřít obrazovku – konkrétní okno aplikace (activity)
            • Spustit službu – práce na pozadí (service); aplikace ji musí dovolit
              spouštět zvenku (exported), jinak Android vrátí chybu
            • Spustit službu na popředí – když Android obyčejné spuštění nepustí
            • Poslat broadcast – zpráva, na kterou aplikace čeká

            Pole
            • Balíček – com.example.app (jde vybrat ze seznamu)
            • Třída – celé jméno, nebo zkráceně .SyncService
            • Akce – např. android.intent.action.VIEW
            • Data – adresa: https://…, tel:123, spotify:track:…

            Parametry (extras), jeden na řádek
            • query=ahoj → text
            • count=5 → celé číslo, enabled=true → ano/ne, ratio=1.5 → desetinné
            • typ jde vynutit: id:long=5, name:string=123, x:float=1.5,
              y:double=2.5, n:int=1, on:bool=true

            Příklady
            • Otevřít obrazovku, akce android.intent.action.VIEW,
              data geo:0,0?q=Praha → mapa
            • Poslat broadcast, balíček aplikace, akce z její dokumentace
        """.trimIndent(),
    )

    private val CONDITION get() = """
        Jednoduchý zápis: hodnota, podmínka a s čím porovnat.

        Výraz – podmínka zapsaná textem, když potřebuješ víc věcí najednou.
        Proměnné vkládáš tlačítkem { } nebo píšeš jménem (ty z bloku
        Nastavit proměnnou).

        • porovnání: == != < <= > >=
        • spojení: a zaroven b, a nebo b, not a (také and / or / && / ||)
        • čísla se porovnávají jako čísla: "10" > 9 platí
        • texty v uvozovkách: stav == "ok"
        • funkce: contains(text, "x"), len(seznam) > 0, starts(url, "https")

        Příklady
        • baterie < 20 zaroven not nabiji
        • stav == "vip" nebo cena > 500
        • len(odpoved.body.items) == 0

        Větve: v nabídce ⋮ přidáš Jinak pokud (další podmínka) a Jinak.
        Celý jazyk popisuje nápověda bloku Skript.
    """.trimIndent()

    private val SCRIPT get() = """
        Krátký program. Výsledek bloku je hodnota za vrat, nebo výsledek
        posledního řádku. Proměnné jsou společné s blokem Nastavit proměnnou:
        co skript nastaví, vidí další kroky, a naopak. Hodnoty z jiných kroků
        vložíš tlačítkem { }, vstup automatizace je vstup.

        Hodnoty
        • čísla 12 a 1.5 (desetinná tečka), texty "ahoj" nebo 'ahoj'
        • true / false, nic (prázdná hodnota)
        • seznam [1, 2, 3], objekt {jmeno: "Jan", vek: 30}
        • text s JSON (třeba odpověď API) se chová jako seznam / objekt

        Operace
        • + - * / % (zbytek) ^ (mocnina), závorky
        • & spojí texty: "Ahoj " & jmeno
        • == != < <= > >=
        • zaroven, nebo, not (také and, or, &&, ||, !)

        Příkazy (anglicky i česky)
        • x = 5, x += 1, seznam[0] = "a", osoba.vek = 31
        • pokud podmínka … jinak pokud … jinak … konec
        • dokud podmínka … konec
        • pro polozka v seznam … konec
        • ukonci (konec opakování), pokracuj (další kolo)
        • vrat hodnota
        • # poznámka do konce řádku

        Čtení z dat
        • seznam[0] první, seznam[-1] poslední
        • odpoved.body.items[0].title

        Funkce – text
        • len(x), upper(x), lower(x), trim(x)
        • replace(text, co, cim), contains(text, co)
        • ==, contains, starts a ends nerozlišují velká a malá písmena
          (stejně jako blok Pokud); přesné porovnání je exact(a, b)
        • starts(text, zacatek), ends(text, konec)
        • split(text, oddelovac), join(seznam, oddelovac)
        • substr(text, od, delka), find(text, co)
        • match(text, regex), matches(text, regex)
        • groups(text, regex) → seznam skupin, match_all(text, regex) → všechny shody
        • replace_regex(text, regex, nahrada) – skupiny jako $1
        • url(odkaz) → {scheme, host, port, path, query, hash}, query jako objekt
        • newer_version("v2.10", "2.9") → true, version_compare(a, b) → -1 / 0 / 1

        Funkce – čísla
        • round(x, mist), floor(x), ceil(x), abs(x), sqrt(x)
        • min(…), max(…), sum(seznam), avg(seznam)
        • num(text), int(x), random(od, do)
        • calc("1 000 * 1,21") – kalkulačka bloku Vypočítat

        Funkce – seznamy a ostatní
        • range(5) → 1 až 5, range(2, 4)
        • push(seznam, x), keys(objekt), values(objekt)
        • json(text), tojson(hodnota), type(x)
        • kdyz(podminka, a, b), date("d. M. yyyy"), now()
        • var("název s mezerou") – proměnná, která nejde napsat jménem

        Skupiny kroků (jako bloky Zkusit, Souběžně…)
        • x = script … konec – vnořený skript; jeho vrat ukončí jen jeho
        • chyba = try(pokusů, pauza, zdvojnásobit) … catch … konec
        • parallel … branch … konec – ve skriptu běží větve po sobě
        • lock("název") … konec, time_limit(10) … konec
        • volani = html_window(html, nadpis) … konec – Okno s HTML: tělo
          odpoví na každé volání stránky (volani.action, volani.data),
          jeho vrat jde stránce; po zavření je volani hodnota zavření
        Tak zapíše celou automatizaci i Zobrazit jako skript.

        Funkce – obrázky
        Každá nakreslí jednu věc a vrátí nový obrázek (soubor PNG), takže je
        řetězíš a výsledek dáš do oznámení nebo jiného bloku. Obrázek je
        vložený obrázek, soubor, https:// adresa nebo výstup kroku. Souřadnice
        jsou v px od levého horního rohu, barvy jako jinde (zelená, #FF9800).
        • img_new(š, v, barva) – prázdné plátno (bez barvy průhledné)
        • img_size(obr) → {width, height}
        • img_scale(obr, 0.7), img_resize(obr, š, v), img_crop(obr, x, y, š, v)
        • img_draw(plátno, obr, x, y, š, v) – vloží obrázek (š, v nepovinné)
        • img_rect(obr, x, y, š, v, barva, zaobleni) – vyplněný obdélník
        • img_border(obr, barva, šířka, zaobleni) – rámeček kolem
        • img_line(obr, x1, y1, x2, y2, barva, šířka)
        • img_circle(obr, x, y, r, barva, šířka) – bez šířky vyplněný
        • img_arc(obr, x, y, r, procent, barva, šířka, barva_pozadí) – kruhový průběh
        • img_text(obr, text, x, y, velikost, barva, "left"/"center"/"right") – y je střed textu
        • img_tint(obr, barva) – celý tvar jednou barvou
        • img_fill(obr, procent, barva, směr, barva_zbytku) – část tvaru
          v barvě podle procent; směr "up" (výchozí), "down", "left", "right"
        • img_bar(obr, x, y, š, v, procent, barva, barva_pozadí, zaobleni) – lišta průběhu
        Česky: obr_novy, obr_velikost, obr_zmen, obr_rozmer, obr_orizni,
        obr_vloz, obr_obdelnik, obr_ramecek, obr_cara, obr_kruh, obr_oblouk,
        obr_text, obr_obarvi, obr_vypln, obr_lista.
        • ikona zmenšená a pod ní lišta:
          p = img_draw(img_new(192, 192), obrazek, 36, 0, 120)
          vrat img_bar(p, 16, 150, 160, 24, volno, "zelená")

        Bloky jako funkce
        Každý blok jde zavolat svým typem. Parametry napíšeš jménem v { },
        nebo jeden po druhém v pořadí, v jakém jsou v bloku.
        • odp = http_request({url: "https://api.example.com/items"})
        • toast("Hotovo: " & len(odp.body.items))
        • set_clipboard(vysledek), vibrate(300)
        • ask_text({title: "Jméno?"}), open_app("Spotify")
        • blok("replace", {source: t, find: "a", replacement: "b"}) – pro
          bloky, které se jmenují stejně jako funkce (replace, text, random)
        Nastavení automatizace → Zobrazit jako skript zapíše tvoje kroky
        takhle, takže uvidíš typ a parametry každého bloku.

        Vestavěné proměnné
        • vstup (input), schranka (clipboard), spusteni (trigger)
        • event("wifi_name"), secret("název")

        Příklad
        soucet = 0
        pro p v odpoved.body.items
            pokud p.price > 100
                soucet += p.price
            konec
        konec
        vrat "Celkem " & round(soucet, 2) & " Kč"
    """.trimIndent()
}
