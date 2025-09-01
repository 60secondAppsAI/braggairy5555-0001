<template> 


    <div>
        <div class="row card-container">
            <div class="col cancellation-card" v-for="cancellation in cancellations" :key="cancellation.cancellationId">
                <div class="cancellation-info">
                
                         <div class="cancellation-image">
                            <img :src="require('@/assets/a01.png')" alt="Cancellation image" class="cancellation-img" />
                        </div>

        		<div class="cancellation-name"><a :href="'#cancellation/' +  cancellation.cancellationId"  target="_blank" class="cancellation-link">{{ cancellation.cancellationDate }}</a></div>
		  	        		<div class="cancellation-detail">{{ cancellation.reason }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        cancellations: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.cancellation-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.cancellation-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.cancellation-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.cancellation-info {
    margin-top: 0px;
}

.cancellation-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.cancellation-details p {
    margin-top: 0px;
    text-align: left;
}

.cancellation-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.cancellation-image {
	height: 200px;

}

.cancellation-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
