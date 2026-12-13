classDiagram
    class Arena {
        -List~Player~ players
        -List~Tournament~ tournaments
        -List~CompetitionFormat~ formats
        +registerPlayer(id, name, nickname) Player
        +createTournament(name, format) Tournament
        +findPlayerById(id) Player
        +findTournamentByName(name) Tournament
        +getPlayers() List~Player~
        +getTournaments() List~Tournament~
        +getFormats() List~CompetitionFormat~
        +seedSampleData() void
    }

    class Player {
        -String id
        -String name
        -String nickname
        +Player(id, name, nickname)
        +getId() String
        +getName() String
        +getNickname() String
        +setName(name) void
        +setNickname(nickname) void
        +equals(o) boolean
        +hashCode() int
        +toString() String
    }

    class Tournament {
        -String name
        -CompetitionFormat format
        -TournamentStatus status
        -List~Player~ participants
        -List~Match~ matches
        +Tournament(name, format)
        +addPlayer(player) void
        +recordMatchResult(p1, p2, score1, score2) void
        +complete() void
        +getPointsFor(player) int
        +getStandings() List~Player~
        +getParticipants() List~Player~
        +getMatches() List~Match~
        +getName() String
        +getFormat() CompetitionFormat
        +getStatus() TournamentStatus
        +equals(o) boolean
        +hashCode() int
    }

    class Match {
        -Player player1
        -Player player2
        -int score1
        -int score2
        -boolean played
        +Match(player1, player2)
        +recordResult(score1, score2) void
        +getWinner() Player
        +involves(player) boolean
        +getPlayer1() Player
        +getPlayer2() Player
        +getScore1() int
        +getScore2() int
        +isPlayed() boolean
    }

    class CompetitionFormat {
        <<abstract>>
        -String formatName
        +CompetitionFormat(formatName)
        +getFormatName() String
        +calculatePoints(player, matches)* int
        +describeRules()* String
        #allowsDraw() boolean
        +acceptsResult(score1, score2) boolean
    }

    class LeagueFormat {
        +LeagueFormat()
        +calculatePoints(player, matches) int
        +describeRules() String
    }

    class KnockoutFormat {
        +KnockoutFormat()
        +calculatePoints(player, matches) int
        +describeRules() String
        #allowsDraw() boolean
    }

    class TournamentStatus {
        <<enumeration>>
        REGISTRATION_OPEN
        IN_PROGRESS
        COMPLETED
        -String displayName
        -boolean finished
        +getDisplayName() String
        +isFinished() boolean
    }

    CompetitionFormat <|-- LeagueFormat
    CompetitionFormat <|-- KnockoutFormat

    Arena o-- Player : manages
    Arena o-- Tournament : manages
    Arena o-- CompetitionFormat : provides

    Tournament --> CompetitionFormat : uses
    Tournament --> TournamentStatus : has status
    Tournament --> Player : participants
    Tournament *-- Match : contains

    Match --> Player : player1
    Match --> Player : player2
