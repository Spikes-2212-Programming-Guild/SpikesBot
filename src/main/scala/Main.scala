import net.dv8tion.jda.api.interactions.commands.OptionType
import net.dv8tion.jda.api.interactions.commands.build.Commands
import net.dv8tion.jda.api.requests.GatewayIntent
import net.dv8tion.jda.api.{JDA, JDABuilder}

import java.time.{Duration, ZoneId, ZonedDateTime}
import java.util
import java.util.concurrent.{Executors, ScheduledExecutorService, TimeUnit}


// the greatest ascii art of all time
private val ASCII_ART ="""
░░░██╗░██╗░██████╗░██████╗░░░███╗░░██████╗░
██████████╗╚════██╗╚════██╗░████║░░╚════██╗
╚═██╔═██╔═╝░░███╔═╝░░███╔═╝██╔██║░░░░███╔═╝
██████████╗██╔══╝░░██╔══╝░░╚═╝██║░░██╔══╝░░
╚██╔═██╔══╝███████╗███████╗███████╗███████╗
░╚═╝░╚═╝░░░╚══════╝╚══════╝╚══════╝╚══════╝
"""
// the scheduler
private val scheduler: ScheduledExecutorService = Executors.newSingleThreadScheduledExecutor()
// ISR time zone
private val SPIKES_TIMEZONE: ZoneId = ZoneId.of("Asia/Jerusalem")
// The Spikes#2212 time
private var SPIKES_TIME: ZonedDateTime = ZonedDateTime.now(SPIKES_TIMEZONE)
  .withHour(22)
  .withMinute(12)
  .withSecond(0)
  .withNano(0)

private val debugChannel = "1133427274994155582"


@main def hello(args: String*): Unit = {

  if (args.length < 1) {
    throw RuntimeException("where token??")
  }
  // your super secret discord token
  val token = args(0)

  val client = JDABuilder.createLight(token, util.EnumSet.of(GatewayIntent.GUILD_MESSAGES, GatewayIntent.DIRECT_MESSAGES, GatewayIntent.MESSAGE_CONTENT))
    .addEventListeners(new EventHandler)
    .build().awaitReady()

  println(ASCII_ART)
  println(s"Logged in as ${client.getSelfUser.getName} -> Hello world!")
  client.getTextChannelById(debugChannel).sendMessage("SpikesBot is up!").queue()

  val commands = client.updateCommands()

  commands.addCommands(Commands.slash("team", "find an FRC team")
    .addOption(OptionType.INTEGER, "team-number", "please provide a team number")
  )

  commands.addCommands(Commands.slash("source-code", "get the source code of this bot"))
  schedule2212(client)
}

def schedule2212(client: JDA): Unit = {

  val now = ZonedDateTime.now(SPIKES_TIMEZONE)

  if (SPIKES_TIME.isBefore(now)) SPIKES_TIME = SPIKES_TIME.plusDays(1)

  val delay = Duration.between(
    now,
    SPIKES_TIME
  ).toMillis

  val messageContent = if (SPIKES_TIME.getMonthValue == SPIKES_TIME.getMinute && SPIKES_TIME.getDayOfMonth == SPIKES_TIME.getHour) ASCII_ART else "22:12"

  scheduler.schedule((() => send2212(client, messageContent)): Runnable, delay, TimeUnit.MILLISECONDS)
  println(s"The next 22:12 message is scheduled in ${delay / 1000 / 60}m.")
}

def send2212(client: JDA, messageContent: String): Unit = {

  client.getGuilds.forEach(guild => guild.getTextChannels.forEach(channel => {
    if (channel.getName == "general") {
      channel.sendMessage(messageContent).queue()
    }
  }))
  schedule2212(client)
}

def msg = "I was compiled by Scala 3. :)"
