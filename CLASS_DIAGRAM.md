classDiagram
    class Arena {
        -List~Player~ players
        -List~Tournament~ tournaments
        -List~CompetitionFormat~ formats
        +registerPlayer(id, name, nickname) Player
        +createTournament(name, format) Tournament
        +findPlayerById(id) Player
        +findTournamentByName(name) Tournament
        +seedSampleData() void
    }
    class Player {
        -String id
        -String name
        -String nickname
        +getId() String
        +getName() String
        +getNickname() String
        +setName(name) void
        +setNickname(nickname) void
        +equals(o) boolean
        +hashCode() int
    }
    class Tournament {
        -String name
        -CompetitionFormat format
        -TournamentStatus status
        -List~Player~ participants
        -List~Match~ matches
        +addPlayer(player) void
        +recordMatchResult(p1, p2, score1, score2) void
        +complete() void
        +getPointsFor(player) int
        +getStandings() List~Player~
    }
    class Match {
        -Player player1
        -Player player2
        -int score1
        -int score2
        -boolean played
        +recordResult(score1, score2) void
        +getWinner() Player
        +involves(player) boolean
    }
    class CompetitionFormat {
        <<abstract>>
        -String formatName
        +calculatePoints(player, matches)* int
        +describeRules()* String
        #allowsDraw() boolean
        +acceptsResult(score1, score2) boolean
    }
    class LeagueFormat {
        +calculatePoints(player, matches) int
        +describeRules() String
    }
    class KnockoutFormat {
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
    Arena o-- Player
    Arena o-- Tournament
    Arena o-- CompetitionFormat
    Tournament --> CompetitionFormat
    Tournament --> TournamentStatus
    Tournament --> Player
    Tournament *-- Match
    Match --> Player
