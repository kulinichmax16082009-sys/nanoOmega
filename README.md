Vítejte v počítačové hře PEXESO!
Autor: Maksym Kulynych
Třída: C1b

O hře:
Tato hra reprezentuje klasické PEXESO, ve které hrači vybírajíkarty pomocí souřadnic (hra vás vždy navede).
Na začátku si můžete zvolit protivníka, herní režim, obtížnost a zda chcete své výsledky uložit do souboru (když budou chtít).
Výsledky se ukládají do souboru s názvem vysledky.txt.
Hru je možné kdykoliv předčasně ukončit – po 15. tahu každého hráče se zobrazí otázka: „Chcete pokračovat?“, na kterou lze odpovědět pouze „ano“ nebo „ne“.
Vítezem hry se považuje ten, kdo získal více stejných karet.
Také menším vítězem se považuje ten, kdo má největší skore.
HHra měří čas strávený hledáním dvojic – čím déle hrajete, tím víc se snižuje skóre.
Pokud se rozhodnete pokračovat se stejným nastavením, hra vám to umožní – skóre se přičítá k předchozí hře.
Níže najdete popis jednotlivých nastavení:

Výběr soupeře:
Na začátku hry si zvolíte, zda chcete hrát proti AI nebo proti ostatním hráčům.
* Hra s AI - reprezentuje hru proti randomu, který zapamatovávát karty, které už byly zkoumany
Pozor! Pamatuje jak vaše, tak i svoje. Pokud ve své pamětí nenajde shodné karty, pokračuje randomem.
Random není moc rozumný a může výbírat karty, které už zkoumal, díky čemu hrač může zvítězit.
* Hra s člověkem - reprezentuje hru s dalším/i hrači na jednom zařízení (nejde hrat online).
Můžete výbrat s kolika lidmi chcete hrat (max. 5 lidi).

Vyběr obtížností:
Po volbě soupeře si vyberete obtížnost. 
Obtížnost se odvíjí od rozměrů herní desky, tedy počtu karet.
Můžete si zvolit buď svoje rozměry, nebo výbrat z nabízených assetů.
Maximální součet stran desky, který si můžete dovolit je 164 (nenašel jsem víc emoji).

Zadání jmena:
Hra vás požádá o zadání jména. Můžete napsat jakékoliv jméno (není nijak omezeno).

Ukládaní do souboru:
Čas konce hry (do milisekund).
Datum, kdy se hra konala.
Stav hry (dokončena / přerušena po 15. tahu),
Údaje o všech hráčích včetně AI,
Vítěze podle počtu dvojic a skóre,
Na konci uloží desku s přehledem všech karet, již byly použity.

Co se nepovedlo:
Nnepovedlo se mi napsat přehlednější kód.
Nepodřilo se mi také vypsat přehlednější desku do konzole.