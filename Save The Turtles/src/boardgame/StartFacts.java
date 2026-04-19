package boardgame;

import java.util.Random;

public class StartFacts {

	/**
	 * This class represents the StartFacts object
	 */
	private static final Random random = new Random();

	// Educational fact for when player passes start square
	private static final String[] FACTS = {
			"🐝 Bees and other pollinators are declining worldwide.\nThis threatens food crops and biodiversity.",
			"😔 Around one million species are at risk of extinction due to human activity.",
			"🪸 Coral reefs support huge marine ecosystems but warming seas are causing mass bleaching events.",
			"🌲 Deforestation destroys wildlife habitats.\nThis reduces the Earth's ability to absorb carbon dioxide.",
			"🥤 Plastic pollution harms marine animals when they mistake plastic for food.",
			"🌾 Wetlands help prevent flooding, store carbon, and provide vital homes for wildlife.",
			"📉 Many endangered species are threatened more by habitat loss than by hunting.",
			"📈 Conservation breeding programmes help rebuild populations of species close to extinction.",
			"🐢 Sea turtles can mistake plastic bags for jellyfish, which can be fatal.",
			"💪 Healthy ecosystems depend on protecting both plants and animals.",
			"🛡️ Protecting one habitat can help hundreds of different species survive.",
			"🌡️ Climate change is shifting where animals and plants can live and breed.",
			"🚜 Some farms leave space for wildlife (land sharing).\nOthers protect separate areas just for nature (land sparing).",
			"🌲 Deforestation happens when forests are cut down.\nThis destroys habitats and releases carbon into the atmosphere.",
			"🔄 Ecological restoration means helping damaged ecosystems recover,\nsuch as planting trees or cleaning polluted rivers.",
			"🏕️ Ecotourism encourages people to visit nature responsibly.\nThis helps protect wildlife and support local communities.",
			"🌡️ Climate change is warming the planet and changing habitats.\nThis makes it harder for some species to survive.",
			"✋ Invasive species are plants or animals introduced to new places.\nThey can harm native wildlife.",
			"🔁 Land sharing mixes farming with wildlife habitats.\nLand sparing protects some land completely for nature.",
			"🫳 Overexploitation happens when humans use wildlife or natural resources faster than they can recover.",
			"🏹 Poaching and the illegal pet trade capture wild animals to sell them.\nThis threatens many endangered species.",
			"⛓️‍💥 Population fragmentation happens when habitats are broken into smaller pieces.\nThis isolates wildlife populations.",
			"🌏 The ozone layer is slowly healing thanks to global agreements that reduced harmful chemicals.",
			"💊 Some wildlife species are threatened because they are used in traditional medicines.",
			"🐸 Amphibians like frogs and salamanders are disappearing faster than many other animals.\nThis is due to disease, pollution, and habitat loss.",
			"♻️ Many countries encourage people to reduce, reuse, and recycle to protect the environment.",
			"🥫 Aluminium cans can be recycled again and again, saving energy and reducing waste.",
			"🐒 Jane Goodall spent decades studying chimpanzees and helping protect them.",
			"📺 David Attenborough has inspired millions to care about nature through wildlife documentaries.",
			"🎬 Jacques Cousteau used underwater films to show people the amazing life in our oceans.",
			"🌳 Wangari Maathai started a movement that planted millions of trees in Kenya.",
			"🦘 Australian conservationist Steve Irwin helped teach people around the world about conserving wildlife.",
			"🐚 Ocean explorer Sylvia Earle has spent her life protecting the world’s oceans.",
			"🐼 American biologist George Schaller’s research helped protect giant pandas and snow leopards.",
			"📖 Rachel Carson’s book Silent Spring helped start the modern environmental movement.",
			"🦍 Dian Fossey helped protect endangered mountain gorillas in Africa.",
			"🪶 English writer John Evelyn warned about air pollution and the loss of forests in the 1600s.",
			"🐧 British naturalist Gerald Durrell founded the Jersey Zoo to help breed endangered animals.",
			"🐘 Kenyan conservationist Paula Kahumbu works to protect elephants and stop wildlife crime.",
			"📝 Indian conservationist Bittu Sahgal founded Sanctuary Asia magazine to promote wildlife protection.",
			"🏕️ The first national park, Yellowstone, was created in 1872 to protect nature and wildlife.",
			"🏞️ National parks protect wildlife and natural habitats so plants and animals can survive.",
			"⚡ Renewable energy comes from sources like the sun, wind, and water that never run out.",
			"☀️ Using renewable energy like solar and wind power helps reduce pollution and protect the planet.",
			"🏝️ Some Pacific island communities are working to protect their homes from rising sea levels.",
			"🚿 Turning off the tap while brushing your teeth can save litres of water.",
			"👕 Buying from charity shops helps reduce waste by giving clothes and items a second life.", };

	/**
	 * Gets a random fact for start square
	 * @return
	 */
	public static String getRandomFact() {
		return FACTS[random.nextInt(FACTS.length)];
	}
}
