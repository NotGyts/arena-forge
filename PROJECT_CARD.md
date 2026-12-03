# Karta e projektit

## Ekipi

Emri i ekipit: Arena Forge

| Emri | Përdoruesi në GitHub |
|------|----------------------|
| Laert Dhima | NotGyts |

Repository: https://github.com/NotGyts/arena-forge

## Ideja

Arena Forge është një program për organizimin dhe menaxhimin e turnamenteve të lojërave. Me anë të tij mund të regjistrohen lojtarë, të krijohen turnamente, të regjistrohen rezultatet e ndeshjeve dhe të shihet renditja.

Programi përdoret nga organizatorët e turnamenteve që duan t'i mbajnë lojtarët, ndeshjet dhe rezultatet të sistemuara në një vend të vetëm.

## Klasat

| Klasa | Përgjegjësia me një fjali |
|-------|----------------------------|
| Arena | Mban listat e lojtarëve dhe turnamenteve dhe menaxhon shtimin apo heqjen e tyre. |
| Player | Ruan të dhënat e lojtarit, si emrin, pseudonimin dhe ID-në unike. |
| Tournament | Mban informacionet e turnamentit, lojtarët pjesëmarrës dhe ndeshjet. |
| Match | Ruan detajet e një ndeshjeje, pikët e arritura dhe fituesin. |
| CompetitionFormat | Përcakton rregullat e përgjithshme se si funksionojnë formatet e ndryshme të turnamenteve. |
| LeagueFormat | Llogarit pikët e lojtarëve në një turnament me sistem lige. |
| KnockoutFormat | Menaxhon eliminimin e lojtarëve dhe kalimin në raundin tjetër. |

## Marrëdhëniet midis klasave

- Trashëgimia: klasa abstrakte `CompetitionFormat` me nënklasat `LeagueFormat` dhe `KnockoutFormat`.
  Metoda që secila nënklasë e zbaton ndryshe: `calculatePoints()`.
- Mban një listë: `Arena` mban listat e lojtarëve dhe turnamenteve dhe është e vetmja klasë që shton ose heq elemente prej tyre.
- Enum: `TournamentStatus` me konstantet `REGISTRATION_OPEN`, `IN_PROGRESS` dhe `COMPLETED`, ku secila ka një emërtim dhe tregon nëse turnamenti ka përfunduar.

## Menuja

1. Regjistrimi i një lojtari të ri.
2. Krijimi i një turnamenti.
3. Shfaqja e lojtarëve dhe turnamenteve.
4. Shtimi i lojtarëve në një turnament.
5. Regjistrimi i rezultateve të ndeshjeve.
6. Shfaqja e renditjes së turnamentit.

## Sprinti 2

Në Sprintin 2, programi do të ruajë të dhënat në skedarë, do të mundësojë planifikimin e ndeshjeve dhe do të shfaqë statistika më të detajuara për lojtarët.

## Ndarja e punës

| Anëtari | Pjesa që do të ndërtojë në fillim |
|---------|-----------------------------------|
| Laert Dhima | 1. Klasat `Player`, `Match` dhe enum-in `TournamentStatus`<br>2. Klasat `CompetitionFormat`, `LeagueFormat` dhe `KnockoutFormat`<br>3. Klasat `Tournament` dhe `Arena`<br>4. Menunë e konsolës dhe klasën kryesore |
