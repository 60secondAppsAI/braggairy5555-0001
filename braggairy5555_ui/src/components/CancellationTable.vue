
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Cancellations</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalCancellations = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalCancellations">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Cancellation</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="CancellationId" type="text" placeholder="Enter CancellationId" v-model="cancellationToAdd.cancellationId"></base-input>
  <base-input label="CancellationDate" type="text" placeholder="Enter CancellationDate" v-model="cancellationToAdd.cancellationDate"></base-input>
  <base-input label="Reason" type="text" placeholder="Enter Reason" v-model="cancellationToAdd.reason"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Cancellations</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="cancellations" :row-key="record => record.CancellationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="cancellationId" slot-scope="dataIndex">
	              	<router-link  :to="`/cancellation/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <CancellationPictureView :cancellations="cancellations" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import CancellationService from "../services/CancellationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import CancellationPictureView from './CancellationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const cancellationsColumns = [
  "cancellationId",
  "cancellationId"
]

export default {
  props: {
    cancellations: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    CancellationPictureView
  },

  data() {
    return {
      modalCancellations: false,
        isTableView: false,

      columns: [
        {
          title: 'Cancellation Id',
		dataIndex: 'cancellationId',
          visible: true,
          scopedSlots: { customRender: 'cancellationId' },
          sorter: true
          //sorter: (a, b) => a.cancellationId - b.cancellationId,
          //sorter: (a, b) => a.cancellationId.localeCompare(b.cancellationId),
        },
        {
          title: 'Cancellation Date',
		dataIndex: 'cancellationDate',
          visible: true,
          scopedSlots: { customRender: 'cancellationDate' },
          sorter: true
          //sorter: (a, b) => a.cancellationDate - b.cancellationDate,
          //sorter: (a, b) => a.cancellationDate.localeCompare(b.cancellationDate),
        },
        {
          title: 'Reason',
		dataIndex: 'reason',
          visible: true,
          scopedSlots: { customRender: 'reason' },
          sorter: true
          //sorter: (a, b) => a.reason - b.reason,
          //sorter: (a, b) => a.reason.localeCompare(b.reason),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} cancellations`,
			},

			cancellations: [],
			cancellationToAdd: {},

			cancellationsTable: {
				columns: [...cancellationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'cancellationId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForCancellationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderCancellationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let cancellationsTableData = [];
			for (let i = 0; i < this.cancellations.length; i++) {
				cancellationsTableData.push({
					id: i,
					cancellationId: this.cancellations[i].cancellationId,
					cancellationId: this.cancellations[i].cancellationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-cancellations', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToProfileDetail(id) {
	      this.$router.push({ name: 'ProfileDetail', params: { profileId: id.toString() }})
	    },
	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToReservationDetail(id) {
	      this.$router.push({ name: 'ReservationDetail', params: { reservationId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToListingAmenityDetail(id) {
	      this.$router.push({ name: 'ListingAmenityDetail', params: { listingAmenityId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToAddressDetail(id) {
	      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
	    },
	    routingToFavoriteDetail(id) {
	      this.$router.push({ name: 'FavoriteDetail', params: { favoriteId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToPhotoDetail(id) {
	      this.$router.push({ name: 'PhotoDetail', params: { photoId: id.toString() }})
	    },
	    routingToCancellationDetail(id) {
	      this.$router.push({ name: 'CancellationDetail', params: { cancellationId: id.toString() }})
	    },
	    routingToComplaintDetail(id) {
	      this.$router.push({ name: 'ComplaintDetail', params: { complaintId: id.toString() }})
	    },
	    routingToRefundDetail(id) {
	      this.$router.push({ name: 'RefundDetail', params: { refundId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToBadgeDetail(id) {
	      this.$router.push({ name: 'BadgeDetail', params: { badgeId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalCancellations = false;
	
	      const currentDate = new Date().getTime();
	      this.cancellationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.cancellationToAdd);
	      console.log(jsonData);
	      
	      const res = await CancellationService.addCancellation(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderCancellationsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.cancellation-link {
	color: #11ba81;
}

</style>
