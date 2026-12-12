import net.dv8tion.jda.api.entities.emoji.Emoji
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent
import net.dv8tion.jda.api.events.message.MessageReceivedEvent
import net.dv8tion.jda.api.hooks.ListenerAdapter

import java.time.ZonedDateTime

class EventHandler extends ListenerAdapter {

  override def onMessageReceived(event: MessageReceivedEvent): Unit = {

    if (event.getAuthor.isBot) return

    // get the actual message
    val message = event.getMessage
    // match it to the correct response
    message.getContentRaw.toLowerCase match {
      // check for spikes prime time
      case "2212" | "22:12" => {
        val timeStamp = ZonedDateTime.ofInstant(message.getTimeCreated.toInstant, SPIKES_TIMEZONE)

        if (timeStamp.getHour == SPIKES_TIME.getHour && timeStamp.getMinute == SPIKES_TIME.getMinute) {

          message.addReaction(Emoji.fromUnicode("🔩")).queue()
          if (timeStamp.getSecond == 0 || (timeStamp.getMonthValue == SPIKES_TIME.getMinute && timeStamp.getDayOfMonth == SPIKES_TIME.getHour)) {
            message.addReaction(Emoji.fromUnicode("🏆")).queue()
          }
        } else {
          message.addReaction(Emoji.fromUnicode("🥴")).queue()
          message.reply("???").queue()
        }
      }
      // check for greetings
      case "hi" | "meow" | "hello" => {
        message.reply(s"Meow, ${message.getAuthor.getEffectiveName}!").queue()
      }
      case _ => {
        if (message.getContentRaw.toLowerCase.contains("scala")) {
          message.reply(msg).queue()
        }
      }
    }
  }

  override def onSlashCommandInteraction(event: SlashCommandInteractionEvent): Unit = {
    event.getName match {
      case "team" => {
        val teamNumber = event.getOption("team-number").getAsInt
        event.reply(s"https://www.thebluealliance.com/team/$teamNumber").queue()
      }
      case "source-code" => {
        event.reply("https://github.com/Spikes-2212-Programming-Guild/SpikesBot").queue()
      }
      case _ =>
        event.reply("I can't handle that command right now :(").setEphemeral(true).queue()
    }
  }
}
